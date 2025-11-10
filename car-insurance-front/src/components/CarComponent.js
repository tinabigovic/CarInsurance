
import React, { useState, useEffect, useReducer } from 'react'
import { async } from 'q';
import { getCars, deleteCar, restoreCar } from "../services/CarService"
import { Link, useParams } from 'react-router-dom';

export default function CarComponent() {


    const [cars, setCars] = useState([]);

    useEffect(() => {
        loadCars(true);

    }, []);

    const loadCars = async (deleted) => {
        await getCars(deleted).then((response) => {
            setCars(response.data);
        })

    };


    const carDelete = async (id) => {
        await deleteCar(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        loadCars(true);
    }

    const carRestore = async (id) => {
        await restoreCar(id)
        loadCars(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addCar">+Add Car</Link>
                <table className="table">
                    <thead>
                        <tr>
                            <th scope="col">id</th>
                            <th scope="col">Year</th>
                            <th scope="col">Brand</th>
                            <th scope="col">Model</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>

                        {
                            cars.map((car) => (
                                <tr key={car.id}>
                                    <td>{car.id}</td>
                                    <td>{car.year}</td>
                                    <td>
                                        {car.model.brand.isDeleted === "true" ? (
                                            <p className="text-danger">{car.model.brand.name}</p>
                                        ) : (
                                            <p>{car.model.brand.name}</p>
                                        )
                                        }
                                    </td>
                                    <td>
                                        {car.model.isDeleted === "true" ? (
                                            <p className="text-danger">{car.model.name}</p>
                                        ) : (
                                            <p>{car.model.name}</p>
                                        )
                                        }
                                    </td>
                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editCar/${car.id}`}>Edit</Link>
                                        {car.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => carRestore(car.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => carDelete(car.id)}
                                            >Delete</button>
                                        )}
                                    </td>
                                </tr>
                            )
                            )}
                    </tbody>
                </table>
            </div>
        </div>
    )
}


