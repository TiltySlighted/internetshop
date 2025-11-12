import React, { Component } from 'react'

export class Categories extends Component {
    constructor(props) {
        super(props)
        this.state = {
            categories : [
                {
                    key: 'all',
                    name: 'Всё'
                },
                {
                    key: 'business',
                    name: 'Деловое'
                },
                {
                    key: 'eco',
                    name: 'Экологичное'
                },
                {
                    key: 'sports',
                    name: 'Спортивное'
                },
                {
                    key: 'street',
                    name: 'Повседневное'
                },
                {
                    key: 'tea',
                    name: 'К чаю'
                },
                {
                    key: 'tech',
                    name: 'Технологии'
                }
            ]
        }
    }
  render() {
    return (
      <div className='categories'>
        {this.state.categories.map(el => (
            <div key={el.key} onClick={() => this.props.chooseCategory(el.key)}>{el.name}</div>
        ))}
      </div>
    )
  }
}

export default Categories