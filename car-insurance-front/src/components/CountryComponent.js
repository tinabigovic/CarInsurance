import React, { useState, useEffect } from 'react'
import axios from 'axios';
import { async } from 'q';
import { Link, useParams } from 'react-router-dom';
import { getCountries, deleteCountry, restoreCountry } from "../services/CountryService";
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';
import { fromUnixTime } from 'date-fns';

export default function CountryCrud() {
    const [countries, setCountries] = useState([]);

    useEffect(() => {
        loadCountries(true);
    }, []);

    const loadCountries = (deleted) => {
        getCountries(deleted).then((response) => {
            setCountries(response.data);
        });
    };

    const countryDelete = async (id) => {
        await deleteCountry(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        loadCountries(true);
    }

    const countryRestore = async (id) => {
        await restoreCountry(id);
        loadCountries(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addCountry">+Add Country</Link>
                <table className='table'>
                    <thead>
                        <tr>
                            <th scope="col">Id</th>
                            <th scope="col">Name</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            countries.map((country) => (
                                <tr key={country.id}>
                                    <td>{country.id}</td>
                                    <td>{country.name}</td>
                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editCountry/${country.id}`}>Edit</Link>
                                        {country.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => countryRestore(country.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => countryDelete(country.id)}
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