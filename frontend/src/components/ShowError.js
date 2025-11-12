import React, { Component } from 'react'

export class ShowError extends Component {
  render() {
    return (
        <div className='err'>
            <div onClick={() => this.props.onError()}>
                <p>Произошла ошибка подключения к серверу!</p>
            </div>
        </div>
    )
  }
}

export default ShowError