const DEFAULT_IMAGE = "/images/default.svg";

const categoriesEl = document.querySelector("#categories");
const statusEl = document.querySelector("#status");
const productsEl = document.querySelector("#products");

// 마지막 상품 요청 번호, 늦게 온 이전 응답을 버릴 때 쓴다
let lastRequest = 0;

// API를 호출해 JSON을 받는다
async function getJson(url) {
  const response = await fetch(url);
  if (!response.ok) {
    throw new Error(`${url} ${response.status}`);
  }
  return response.json();
}

// 카테고리 버튼을 만든다
function createCategoryButton(id, name) {
  const button = document.createElement("button");
  button.type = "button";
  button.textContent = name;
  button.dataset.id = id;
  button.addEventListener("click", () => selectCategory(id));
  return button;
}

// 상품 카드를 만든다
function createProductCard(product) {
  const image = document.createElement("img");
  image.src = product.imageUrl ?? DEFAULT_IMAGE;
  image.alt = "";
  image.addEventListener("error", () => { image.src = DEFAULT_IMAGE; }, { once: true });

  const name = document.createElement("span");
  name.className = "product-name";
  name.textContent = product.name;

  const link = document.createElement("a");
  link.href = `/product.html?id=${product.id}`;
  link.append(image, name, createPrice(product.lowestPrice));

  const item = document.createElement("li");
  item.append(link);
  return item;
}

// 최저가를 만든다, 판매처가 없으면 안내를 보여준다
function createPrice(lowestPrice) {
  const price = document.createElement("span");
  price.className = "product-price";
  if (lowestPrice === null) {
    price.classList.add("none");
    price.textContent = "판매처 없음";
    return price;
  }
  const label = document.createElement("small");
  label.textContent = "최저 ";
  price.append(label, `${lowestPrice.toLocaleString("ko-KR")}원`);
  return price;
}

// 카테고리를 고르고 주소에 남긴다, 빈 값이면 전체
function selectCategory(id) {
  history.replaceState(null, "", id ? `?categoryId=${id}` : location.pathname);
  loadProducts(id);
}

// 상품 목록을 불러와 보여준다
async function loadProducts(id) {
  const request = ++lastRequest;
  for (const button of categoriesEl.children) {
    button.setAttribute("aria-pressed", String(button.dataset.id === String(id)));
  }
  statusEl.textContent = "상품을 불러오는 중입니다.";
  try {
    const data = await getJson(id ? `/api/products?categoryId=${encodeURIComponent(id)}` : "/api/products");
    if (request !== lastRequest) {
      return;
    }
    productsEl.replaceChildren(...data.items.map(createProductCard));
    statusEl.textContent = describe(data);
  } catch (error) {
    if (request !== lastRequest) {
      return;
    }
    console.error(error);
    productsEl.replaceChildren();
    statusEl.textContent = "상품을 불러오지 못했습니다. 잠시 후 다시 시도해 주세요.";
  }
}

// 상품 개수 안내 문구
function describe({ items, totalItems }) {
  if (totalItems === 0) {
    return "상품이 없습니다.";
  }
  return items.length < totalItems ? `상품 ${totalItems}개 중 ${items.length}개` : `상품 ${totalItems}개`;
}

// 첫 화면을 준비한다
async function start() {
  categoriesEl.append(createCategoryButton("", "전체"));
  try {
    const categories = await getJson("/api/categories");
    categoriesEl.append(...categories.map(({ id, name }) => createCategoryButton(id, name)));
  } catch (error) {
    console.error(error);
  }
  loadProducts(new URLSearchParams(location.search).get("categoryId") ?? "");
}

start();
