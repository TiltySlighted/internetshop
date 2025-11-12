import React from "react"
import Header from "./components/Header"
import Footer from "./components/Footer"
import Items from "./components/Items"
import Categories from "./components/Categories"
import ShowFullItem from "./components/ShowFullItem"
import ShowSuccess from "./components/ShowSuccess"
import ShowError from "./components/ShowError"

class App extends React.Component {
  constructor (props) {
    super(props)
    this.state = {
      orders: [],
      currentItems: [],
      items: [],
      showFullItem: false,
      success: false,
      shopError: false,
      fullItem: {},
      isLoading: true, // Состояние загрузки
      error: null // Состояние ошибки
    }
    this.state.currentItems = this.state.items
    this.addToOrder = this.addToOrder.bind(this)
    this.deleteOrder = this.deleteOrder.bind(this)
    this.chooseCategory = this.chooseCategory.bind(this)
    this.onShowItem = this.onShowItem.bind(this)
    this.handleClick = this.handleClick.bind(this)
    this.onSuccess = this.onSuccess.bind(this)
    this.onError = this.onError.bind(this)
  }

// Добавляем метод для загрузки данных
async componentDidMount() {
  try {
    const response = await fetch('http://localhost:8080/itemlist/getall');
    if (!response.ok) {
      throw new Error('Network response was not ok');
    }
    const data = await response.json();
    
    // Преобразуем данные, добавляя недостающие поля и переименовывая description в desc
    const items = data.map(item => ({
      ...item,
      desc: item.description, // Переименовываем description в desc
      amount: '1' // Добавляем поле amount
    }));
    
	// Ставим флаг, что сайт закончил загрузку
    this.setState({
      items,
      currentItems: items,
      isLoading: false
    });
  } catch (error) {
    this.setState({
      error: error.message,
      isLoading: false,
      shopError: true
    });
    console.error('Error fetching data:', error);
  }
}

  render() {
    const { isLoading, error } = this.state;
  
    if (isLoading) {
      return (<div>Загрузка. Пожалуйста, подождите...</div>);
    }
  
    if (error) {
      return (<div>Ошибка: {error}</div>);
    }

    return (
      <div className="wrapper">
        <Header orders={this.state.orders} handleClick={this.handleClick} onDelete={this.deleteOrder}/>
        <Categories chooseCategory = {this.chooseCategory}/>
        <Items onShowItem={this.onShowItem} items={this.state.currentItems} onAdd={this.addToOrder}/>

        {this.state.showFullItem && <ShowFullItem onShowItem={this.onShowItem} item = {this.state.fullItem}/>}
        {this.state.success && <ShowSuccess onSuccess={this.onSuccess}/>}
        {this.state.shopError && <ShowError onError={this.onError}/>}

        <Footer />
      </div>
    );
  }

  onSuccess() {
    this.setState({ success: !this.state.success})
  }

  onError() {
    this.setState({ shopError: !this.state.shopError})
  }

  handleClick() {
    // Создаем массив заказов в нужном формате
    const orderItems = this.state.orders.map(order => ({
      itemId: order.id,
      amount: parseInt(order.amount) || 1 // Преобразуем в число, по умолчанию 1
    }));

    // Формируем объект для отправки
    const userOrder = {
      items: orderItems
    };
    fetch("http://localhost:8080/shoporder/add", {
      method:"POST",
      headers:{"Content-Type":"application/json"},
      body:JSON.stringify(userOrder)
    })
    .then((response) => {
      if (!response.ok) {
        throw new Error("Network response was not ok");
      }
    })
    .then((data) => {
      this.setState({ success: !this.state.success });
    })
    .catch((error) => {
      // Handle errors (e.g., display an error message)
      console.error("Error during fetch:", error);
      this.setState({ shopError: !this.state.shopError })
    });
  }

  onShowItem(item) {
    this.setState({ fullItem: item })
    this.setState({ showFullItem: !this.state.showFullItem })
  }

  chooseCategory(category) {
    if(category === 'all') {
      this.setState({
        currentItems: this.state.items
      })
      return
    }
    this.setState({
      currentItems: this.state.items.filter(el => el.category === category)
    })
  }

  deleteOrder(id) {
    this.setState({ orders: this.state.orders.filter(el => el.id !== id) })
    this.state.orders.forEach(el => {
      if (el.id === id)
        el.amount = '1'
    })
  }

  addToOrder(item) {
    let isInArray = false
    this.state.orders.forEach(el => {
      if (el.id === item.id) {
        isInArray = true
        el.amount = Number.parseInt(el.amount) + 1
        this.setState({orders: [...this.state.orders]})
      }
    })
    if (!isInArray)
      this.setState({orders: [...this.state.orders, item] } )
  }
}

export default App;
