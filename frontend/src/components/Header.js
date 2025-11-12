import React, { useState } from 'react'
import { FaShoppingCart } from "react-icons/fa";
import Order from './Order';

const showOrders = (props) => {
  let summa = 0
  props.orders.forEach(el => {
    const price = Number.parseFloat(el.price);
    const amount = Number.parseInt(el.amount);
    summa += price * amount;
  })
  return (<div>
    {props.orders.map(el => (
    <Order onDelete={props.onDelete} key={el.id} item={el} />
    ))}
    <p className='summa'>Сумма: {new Intl.NumberFormat().format(summa)} руб.</p>
    <b className='place-order' onClick={() => props.handleClick()}>Заказать!</b>
  </div>)
}

const showNothing = () => {
  return(<div className='empty'>
    <h2>Корзина пуста</h2>
  </div>)
}


export default function Header(props) {
  let[cartOpen, setCartOpen] = useState(false)

  return (
    <header>
        <div>
            <span className='logo'>GiftSets</span>
            <FaShoppingCart onClick={() => setCartOpen(cartOpen = !cartOpen)} className={`shop-cart-button ${cartOpen && 'active'}`}/>
            
            {cartOpen && (
              <div className='shop-cart'>
                {props.orders.length > 0 ?
                showOrders(props) : showNothing()}
              </div>
            )}
        </div>
        <div className='presentation'></div>
    </header>
  )
}
