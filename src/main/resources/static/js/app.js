/* ===== GLOBAL APP LOGIC ===== */

// Utility
function toast(message, type = 'success') {
    const el = document.createElement('div');
    el.className = 'toast';
    el.style.background = type === 'success' ? 'var(--success)' : 'var(--danger)';
    el.textContent = message;
    document.body.appendChild(el);
    setTimeout(() => el.remove(), 3000);
}

function loadProducts() {
    fetch('/api/products')
        .then(r => r.json())
        .then(data => {
            const grid = document.getElementById('products-grid');
            grid.innerHTML = '';
            if (data.status === 'success' && Array.isArray(data.products)) {
                data.products.forEach(product => {
                    const card = document.createElement('div');
                    card.className = 'product-card';
                    card.setAttribute('data-category', product.category || '');

                    let priceText = product.price;
                    if (typeof product.price === 'number') {
                        priceText = `${product.price.toLocaleString('en-US', {minimumFractionDigits: 2})}`;
                    }

                    card.innerHTML = `
                        <div class="card-header">
                            <span class="product-name">${esc(product.name || 'Unknown')}</span>
                            <span class="product-category">${esc(product.category || 'General')}</span>
                        </div>
                        <div class="product-price">$${priceText}</div>
                        <div class="product-desc">${esc(product.description || '')}</div>
                        <div class="product-actions">
                            <button class="btn-delete" onclick="deleteProduct(${product.id || 0}, this)"><i class="fas fa-trash"></i> Delete</button>
                        </div>
                    `;
                    grid.appendChild(card);
                });
                document.getElementById('product-count').textContent = data.products.length;
            } else {
                grid.innerHTML = '<div style="grid-column: 1/-1; text-align: center; color: var(--text-light); padding: 2rem;">No products found. Add one above!</div>';
            }
        })
        .catch(() => {
            document.getElementById('products-grid').innerHTML = '<div style="grid-column:1/-1; text-align:center; color:var(--text-light); padding:2rem;">Failed to load products</div>';
        });
}

function deleteProduct(id, btn) {
    if (!confirm('Delete this product?')) return;
    fetch(`/api/products/${id}`, { method: 'DELETE' })
        .then(() => {
            btn.closest('.product-card').remove();
            document.getElementById('product-count').textContent = parseInt(document.getElementById('product-count').textContent) - 1;
            toast('Product deleted');
        })
        .catch(() => toast('Error deleting product', 'error'));
}

function toggleProductForm() {
    const form = document.getElementById('product-form');
    form.style.display = form.style.display === 'none' ? 'block' : 'none';
}

function esc(str) {
    const div = document.createElement('div');
    div.textContent = str || '';
    return div.innerHTML;
}

// Product form submit
document.getElementById('add-product-form')?.addEventListener('submit', e => {
    e.preventDefault();
    const name = document.getElementById('prod-name').value.trim();
    const price = parseFloat(document.getElementById('prod-price').value);
    const category = document.getElementById('prod-category').value.trim();
    const desc = document.getElementById('prod-desc').value.trim();

    if (!name || !price || !category) {
        toast('Please fill all required fields', 'error');
        return;
    }

    const payload = { name, price, category, description: desc || null };
    fetch('/api/products', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    })
    .then(r => r.json())
    .then(data => {
        document.getElementById('product-form').style.display = 'none';
        document.getElementById('prod-name').value = '';
        document.getElementById('prod-price').value = '';
        document.getElementById('prod-category').value = '';
        document.getElementById('prod-desc').value = '';
        toast('Product added!');
        loadProducts();
    })
    .catch(() => toast('Error adding product', 'error'));
});

document.getElementById('cancel-product-btn')?.addEventListener('click', toggleProductForm);

// Search
document.getElementById('search-btn')?.addEventListener('click', () => {
    const q = document.getElementById('product-search').value.trim();
    fetch(`/api/products/search?q=${encodeURIComponent(q)}`)
        .then(r => r.json())
        .then(data => {
            loadProducts();
            toast('Search completed');
        })
        .catch(() => toast('Search failed', 'error'));
});

// ===== EXTERNAL: EXCHANGE RATES =====
function loadExchangeRates() {
    const area = document.getElementById('exchange-result');
    area.innerHTML = '<div class="result-placeholder"><i class="fas fa-spinner fa-spin"></i> Loading...</div>';
    fetch('/api/exchange')
        .then(r => r.json())
        .then(data => {
            area.innerHTML = '';
            if (data.status === 'success' && data.data) {
                const d = data.data;
                let html = '<div style="display:flex; gap:0.75rem; flex-wrap:wrap;">';
                for (const [currency, rates] of Object.entries(d)) {
                    html += `<span style="background:#f1f5f9; padding:0.35rem 0.75rem; border-radius:20px; font-size:0.85rem; white-space:nowrap;">
                        <strong style="color:var(--primary)">${esc(currency)}</strong>: ${JSON.stringify(rates)}
                    </span>`;
                }
                html += '</div>';
                area.innerHTML = html;
            } else {
                area.innerHTML = '<div class="result-placeholder"><i class="fas fa-info-circle"></i> No exchange data</div>';
            }
        })
        .catch(() => {
            area.innerHTML = '<div class="result-placeholder"><i class="fas fa-exclamation-triangle"></i> External service unavailable</div>';
        });
}

// ===== EXTERNAL: WEATHER =====
function loadWeather() {
    const city = document.getElementById('weather-city').value.trim() || 'Paris';
    const area = document.getElementById('weather-result');
    area.innerHTML = '<div class="result-placeholder"><i class="fas fa-spinner fa-spin"></i> Fetching...</div>';

    fetch(`/api/weather?city=${encodeURIComponent(city)}`)
        .then(r => r.json())
        .then(data => {
            area.innerHTML = '';
            if (data.status === 'success' && data.data) {
                const w = data.data;
                area.innerHTML = `
                    <div class="weather-result">
                        <i class="fas fa-cloud-sun" style="font-size:3rem; color:var(--primary);"></i>
                        <div class="temp-display">${w.temperature || '--'}°C</div>
                        <div class="weather-desc">${esc(w.description || 'Checking...')}</div>
                        <div class="weather-meta">
                            <span><i class="fas fa-tint"></i> ${w.humidity || '--'}%</span>
                            <span><i class="fas fa-wind"></i> ${w.wind_speed || '--'} km/h</span>
                        </div>
                    </div>
                `;
            } else {
                area.innerHTML = '<div class="result-placeholder"><i class="fas fa-exclamation-triangle"></i> Weather unavailable</div>';
            }
        })
        .catch(() => {
            area.innerHTML = '<div class="result-placeholder"><i class="fas fa-exclamation-triangle"></i> Weather service error</div>';
        });
}

// ===== HEALTH CHECK =====
function checkHealth() {
    const area = document.getElementById('health-result');
    area.innerHTML = '<div class="result-placeholder"><i class="fas fa-spinner fa-spin"></i> Checking...</div>';

    fetch('/api/health')
        .then(r => r.json())
        .then(data => {
            area.innerHTML = '';
            area.classList.add(data.status === 'UP' ? 'success' : 'error');
            area.innerHTML = `
                <i class="fas ${data.status === 'UP' ? 'fa-check-circle' : 'fa-times-circle'}" style="font-size:1.5rem; margin-top:0.25rem;"></i>
                <span><strong>Status:</strong> ${esc(data.status || 'UNKNOWN')}</span>
                <br><small style="opacity:0.7">${data.timestamp || ''}</small>
            `;
        })
        .catch(() => {
            area.innerHTML = '<div class="result-placeholder"><i class="fas fa-exclamation-triangle"></i> Health check failed</div>';
        });
}

// ===== INIT =====
document.addEventListener('DOMContentLoaded', () => {
    loadProducts();
    loadExchangeRates();
    loadWeather();
});
