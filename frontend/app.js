const API_BASE = 'http://localhost:8080/api/products';
let currentProducts = [];
let currentCategory = '';

document.addEventListener('DOMContentLoaded', () => {
    loadProducts();
    document.getElementById('category').addEventListener('change', filterProducts);
    document.getElementById('add-form').addEventListener('submit', addProduct);
    document.getElementById('edit-form').addEventListener('submit', updateProduct);
    document.getElementById('cancel-edit').addEventListener('click', cancelEdit);
});

async function loadProducts() {
    try {
        const response = await fetch(API_BASE);
        currentProducts = await response.json();
        displayProducts(currentProducts);
    } catch (error) {
        console.error('Error loading products:', error);
    }
}

function displayProducts(products) {
    const container = document.getElementById('products');
    container.innerHTML = '';
    products.forEach(product => {
        const div = document.createElement('div');
        div.className = 'product';
        div.innerHTML = `
            <img src="${product.image}" alt="${product.title}">
            <h3>${product.title}</h3>
            <p>$${product.price}</p>
            <p>${product.category}</p>
            <button onclick="viewDetails(${product.id})">View Details</button>
            <button onclick="editProduct(${product.id})">Edit</button>
            <button onclick="deleteProduct(${product.id})">Delete</button>
        `;
        container.appendChild(div);
    });
}

async function viewDetails(id) {
    try {
        const response = await fetch(`${API_BASE}/${id}`);
        const product = await response.json();
        const details = document.getElementById('product-details');
        details.innerHTML = `
            <img src="${product.image}" alt="${product.title}">
            <h3>${product.title}</h3>
            <p>Price: $${product.price}</p>
            <p>Category: ${product.category}</p>
            <p>Description: ${product.description}</p>
            <p>Rating: ${product.rating.rate} (${product.rating.count} reviews)</p>
        `;
        details.style.display = 'block';
    } catch (error) {
        console.error('Error viewing details:', error);
    }
}

function filterProducts() {
    const category = document.getElementById('category').value;
    currentCategory = category;
    if (category) {
        loadProductsByCategory(category);
    } else {
        loadProducts();
    }
}

async function loadProductsByCategory(category) {
    try {
        const response = await fetch(`${API_BASE}/category/${category}`);
        const products = await response.json();
        displayProducts(products);
    } catch (error) {
        console.error('Error loading products by category:', error);
    }
}

async function addProduct(event) {
    event.preventDefault();
    const product = {
        title: document.getElementById('title').value,
        price: parseFloat(document.getElementById('price').value),
        category: document.getElementById('category-add').value,
        description: document.getElementById('description').value,
        image: document.getElementById('image').value,
        rating: { rate: 0, count: 0 }
    };
    try {
        const response = await fetch(API_BASE, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(product)
        });
        if (response.ok) {
            loadProducts();
            document.getElementById('add-form').reset();
        }
    } catch (error) {
        console.error('Error adding product:', error);
    }
}

let editingId = null;

function editProduct(id) {
    const product = currentProducts.find(p => p.id === id);
    if (product) {
        editingId = id;
        document.getElementById('edit-title').value = product.title;
        document.getElementById('edit-price').value = product.price;
        document.getElementById('edit-category').value = product.category;
        document.getElementById('edit-description').value = product.description;
        document.getElementById('edit-image').value = product.image;
        document.getElementById('edit-product').style.display = 'block';
    }
}

async function updateProduct(event) {
    event.preventDefault();
    const product = {
        title: document.getElementById('edit-title').value,
        price: parseFloat(document.getElementById('edit-price').value),
        category: document.getElementById('edit-category').value,
        description: document.getElementById('edit-description').value,
        image: document.getElementById('edit-image').value,
        rating: { rate: 0, count: 0 }
    };
    try {
        await fetch(`${API_BASE}/${editingId}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(product)
        });
        loadProducts();
        cancelEdit();
    } catch (error) {
        console.error('Error updating product:', error);
    }
}

function cancelEdit() {
    editingId = null;
    document.getElementById('edit-product').style.display = 'none';
    document.getElementById('edit-form').reset();
}

async function deleteProduct(id) {
    if (confirm('Are you sure you want to delete this product?')) {
        try {
            await fetch(`${API_BASE}/${id}`, { method: 'DELETE' });
            loadProducts();
        } catch (error) {
            console.error('Error deleting product:', error);
        }
    }
}