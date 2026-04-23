/**
 * 
 */

 addEventListener("DOMContentLoaded", () => {
	 fetch('/product')
	 	.then(response => {
			 if( ! response.ok){
				 return response.json()
				 .then(errorBody => {
					 throw new Error(errorBody.detail);
				 })
			 }
			 return response.json();
		 })
	 	.then(body => {
			 const productList = document.getElementById('product-list');
			 body.forEach(product => {
				 const row = document.createElement('tr')
				 row.innerHTML = `
				 	<td>${product.name}</td>
				 	<td>${product.price}</td>
				 	<td><button onclick="addToCart(${product.id})">追加</button></td>
				 `;
				 productList.appendChild(row);
			 })
		 })
		 .catch(error => {
			 window.location.href = '/error.html';
			 console.log(error);
		})
		// カート情報取得
		getAllCart();
});

function addToCart(productId) {
    fetch(`/cart/${productId}`, {
        method: 'POST'
    })
    .then(response => {
        if (!response.ok) {
            // エラー時だけ中身を見る
            return response.text().then(text => { throw new Error(text) });
        }
        // 戻り値(void)を解析せずに次に進む
        return; 
    })
    .then(() => {
        // カート情報取得を呼び出す
        getAllCart();
    })
    .catch(error => {
        console.error(error);
        window.location.href = '/error.html';
    });
}

function purchaseCart() {
    fetch(`/cart/purchase`, {
        method: 'POST'
    })
    .then(response => {
        if (!response.ok) {
            // エラー時だけ中身を見る
            return response.text().then(text => { throw new Error(text) });
        }
        // 戻り値(void)を解析せずに次に進む
        return; 
    })
    .then(() => {
        // カート情報取得を呼び出す
        getAllCart();
    })
    .catch(error => {
        console.error(error);
        window.location.href = '/error.html';
    });
}

function updateCart(cartId, quantity) {
    // アラートが出るなら、ここは確実に動いています
    console.log("通信開始 - ID:", cartId, "個数:", quantity);

    fetch('/cart', {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            id: cartId,
            quantity: parseInt(quantity) // 数値として送る
        })
    })
    .then(response => {
        if (response.ok) {
            console.log("更新成功！");
            getAllCart(); // カート一覧を再表示
        } else {
            console.error("サーバ側でエラーが発生しました。ステータス:", response.status);
        }
    })
    .catch(error => {
        console.error("通信そのものに失敗しました:", error);
    });
}

function deleteCart(cartId) {
        fetch(`/cart/${cartId}`, {
        			method: 'DELETE'
    			})
    .then(response => {
        if (response.ok) {
            console.log("削除成功！");
            getAllCart(); // カート一覧を再表示
        } else {
            console.error("サーバ側でエラーが発生しました。ステータス:", response.status);
        }
    })
    .catch(error => {
        console.error("通信そのものに失敗しました:", error);
    });
}
 
 function getAllCart(){
	 fetch('/cart')
		 	.then(response => {
				 if( ! response.ok){
					 return response.json()
					 .then(errorBody => {
						 throw new Error(errorBody.detail);
					 })
				 }
				 return response.json();
			 })
		 	.then(body => {
				 const productList = document.getElementById('cart-list');
				 productList.innerHTML = '';
				 body.forEach(cart => {
					 const row = document.createElement('tr')
					 row.innerHTML = `
					 	<td>${cart.product.name}</td>
					 	<td>
					 	  <input type="number" min="1"
					 	  value = "${cart.quantity}"
					 	  onchange = "updateCart('${cart.id}', this.value)"
					 	  />
					 	</td>
					 	<td>${cart.product.price * cart.quantity}</td>
					 	<td><button onclick="deleteCart(${cart.id})">削除</button></td>
					 `;
					 productList.appendChild(row);
				 })
				 changePurchaseButton(body.length);
			 })
			 .catch(error => {
				 window.location.href = '/error.html';
				 console.log(error);
			 });
 }
 
 function changePurchaseButton(CartItemCount){
	 const purchaseButton = document.getElementById('purchase-button');
	 purchaseButton.disabled = CartItemCount === 0;
 }
 
 