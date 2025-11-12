import React, { Component } from 'react'

export class ShowSuccess extends Component {
  render() {
    return (
        <div className='success'>
            <div onClick={() => this.props.onSuccess()}>
                <p>Заказ был успешно отправлен!</p>
            </div>
      </div>
    )
  }
}

export default ShowSuccess