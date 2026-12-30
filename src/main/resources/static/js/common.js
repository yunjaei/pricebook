const DEFAULT_IMAGE = "/images/default.svg";

// API를 호출해 JSON을 받는다, 실패하면 상태 코드를 담아 오류를 던진다
export async function getJson(url) {
  const response = await fetch(url);
  if (!response.ok) {
    const error = new Error(`${url} ${response.status}`);
    error.status = response.status;
    throw error;
  }
  return response.json();
}

// 상품 사진을 만든다, 없거나 깨지면 기본 그림을 쓴다
export function createImage(imageUrl) {
  const image = document.createElement("img");
  image.alt = "";
  image.addEventListener("error", () => { image.src = DEFAULT_IMAGE; }, { once: true });
  image.src = imageUrl ?? DEFAULT_IMAGE;
  return image;
}

// 가격을 89,000원 모양으로 바꾼다
export function formatPrice(price) {
  return `${price.toLocaleString("ko-KR")}원`;
}
