console.log("externo")

document.addEventListener('DOMContentLoaded', function() {
const scrollToTopBtn = document.getElementById('boton');

scrollToTopBtn.addEventListener('click', function() {
window.scrollTo({
top: 0,
behavior: 'smooth'
});
});
});
 

let cartCount = 0;

// Aumentar carrito cuando se agrega un producto
function addToCart() {
    cartCount++;
    document.getElementById("cartCount").innerText = cartCount;
}

// Mostrar carrito (por ahora una alerta)
function openCart() {
    alert("Tienes " + cartCount + " productos en tu carrito.");
}

let cart = [];

function addToCart(name, price) {
    cart.push({ name, price });

    // Actualizar contador
    document.getElementById("cartCount").textContent = cart.length;

    // Animación del carrito
    let icon = document.getElementById("cartIcon");
    icon.classList.add("cart-bounce");
    setTimeout(() => icon.classList.remove("cart-bounce"), 400);
}

function openCart() {
    let modal = new bootstrap.Modal(document.getElementById("cartModal"));
    updateCartDisplay();
    modal.show();
}

function updateCartDisplay() {
    let cartList = document.getElementById("cartItems");
    cartList.innerHTML = "";

    if (cart.length === 0) {
        cartList.innerHTML = `<li class="list-group-item text-center">Tu carrito está vacío</li>`;
        return;
    }

    cart.forEach((item, index) => {
        cartList.innerHTML += `
            <li class="list-group-item d-flex justify-content-between align-items-center">
                <span>${item.name}</span>
                <span>$${item.price}</span>
                <button class="btn btn-danger btn-sm" onclick="removeItem(${index})">X</button>
            </li>
        `;
    });
}

function removeItem(index) {
    cart.splice(index, 1);
    document.getElementById("cartCount").textContent = cart.length;
    updateCartDisplay();
}

function finalizarCompra() {
    if (cart.length === 0) {
        alert("Tu carrito está vacío.");
        return;
    }

    alert("Gracias por tu compra ❤️");
    cart = [];
    document.getElementById("cartCount").textContent = 0;
    updateCartDisplay();
}


function addToCart(name, price, buttonElement) {
    cart.push({ name, price });

    // Actualizar contador
    document.getElementById("cartCount").textContent = cart.length;

    // Animación del ícono del carrito
    let icon = document.getElementById("cartIcon");
    icon.classList.add("cart-bounce");
    setTimeout(() => icon.classList.remove("cart-bounce"), 400);

    // Animación del botón
    buttonElement.classList.add("button-bounce");
    setTimeout(() => {
        buttonElement.classList.remove("button-bounce");
    }, 400);
}
