import React, { useState, useEffect } from 'react'
import { async } from 'q';
import { Link } from 'react-router-dom';
import { getCities, deleteCity, restoreCity } from '../services/CityService';
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';

export default function CityCrud() {
    const [cities, setCities] = useState([]);

    useEffect(() => {
        loadCities(true);
    }, []);

    const loadCities = (deleted) => {
        getCities(deleted).then((response) => {
            setCities(response.data);
        });
    };

    const cityDelete = async (id) => {
        await deleteCity(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        loadCities(true);
    }

    const cityRestore = async (id) => {
        await restoreCity(id);
        loadCities(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addCity">+Add City</Link>
                <table className='table'>
                    <thead>
                        <tr>
                            <th scope="col">Id</th>
                            <th scope="col">Name</th>
                            <th scope="col">Country</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            cities.map((city) => (
                                <tr key={city.id}>
                                    <td>{city.id}</td>
                                    <td>{city.name}</td>
                                    <td>
                                        {city.country.isDeleted == "true" ? (
                                            <p className="text-danger">{city.country.name}</p>
                                        ) : (
                                            <p> {city.country.name} </p>
                                        )
                                        }
                                    </td>
                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editCity/${city.id}`}>Edit</Link>
                                        {city.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => cityRestore(city.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => cityDelete(city.id)}
                                            >Delete</button>
                                        )}
                                    </td>
                                </tr>
                            )
                            )
                        }
                    </tbody>
                </table>
            </div>
        </div>
    )
}