import { createImage, formatPrice, getJson } from "/js/common.js";

const statusEl = document.querySelector("#status");

// 판매처 한 줄을 만든다
function createOffer(offer, lowestPrice) {
  const seller = document.createElement("span");
  seller.className = "offer-seller";
  seller.textContent = offer.seller;

  const price = document.createElement("strong");
  price.textContent = formatPrice(offer.price);

  const item = document.createElement("li");
  item.append(seller, price);
  if (offer.price === lowestPrice) {
    item.classList.add("lowest");
    const badge = document.createElement("span");
    badge.className = "badge";
    badge.textContent = "최저가";
    seller.append(badge);
  }
  if (isWebUrl(offer.productUrl)) {
    item.append(createShopLink(offer));
  }
  return item;
}

// 판매처 페이지를 새 탭으로 여는 링크를 만든다
function createShopLink({ seller, productUrl }) {
  const link = document.createElement("a");
  link.href = productUrl;
  link.target = "_blank";
  link.rel = "noopener noreferrer";
  link.textContent = "보러 가기";
  link.setAttribute("aria-label", `${seller} 보러 가기 (새 탭)`);
  return link;
}

// http 주소만 링크로 쓴다
function isWebUrl(url) {
  return /^https?:\/\//.test(url ?? "");
}

// 상품 정보를 화면에 채운다
function showProduct(product) {
  document.title = `${product.name} | pricebook`;
  document.querySelector("#product-image").append(createImage(product.imageUrl));
  document.querySelector("#product-category").textContent = product.category.name;
  document.querySelector("#product-name").textContent = product.name;
  document.querySelector("#no-offers").hidden = product.offers.length > 0;
  document.querySelector("#offers").append(
    ...product.offers.map((offer) => createOffer(offer, product.offers[0].price)));
  document.querySelector("#product").hidden = false;
  statusEl.hidden = true;
}

// 주소의 상품 번호로 상세를 불러온다
async function start() {
  const id = new URLSearchParams(location.search).get("id");
  if (!/^\d+$/.test(id ?? "")) {
    statusEl.textContent = "상품을 찾을 수 없습니다.";
    return;
  }
  try {
    showProduct(await getJson(`/api/products/${id}`));
  } catch (error) {
    console.error(error);
    statusEl.textContent = error.status === 404 || error.status === 400
      ? "상품을 찾을 수 없습니다."
      : "상품을 불러오지 못했습니다. 잠시 후 다시 시도해 주세요.";
  }
}

start();
