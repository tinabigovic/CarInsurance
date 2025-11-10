import axios from "axios";
import { useEffect } from "react";
import { Link, useNavigate, useParams } from "react-router-dom"
import React, { useState } from "react";
import { getCountries, getCountryById } from "../services/CountryService";
import { getCityById, updateCity } from '../services/CityService';

export default function EditCity() {
    const [name, setName] = useState('')
    const [isDeleted, setDeleted] = useState('')
    const [country, setCountry] = useState('')
    const [countries, setCountries] = useState([])
    const { id } = useParams();
    const navigate = useNavigate();

    useEffect(() => {
        loadCity()
        getcountries(true);
    }, []);

    const getcountries = (deleted) => {
        getCountries(deleted).then((response) => {
            setCountries(response.data);
        });
    };

    const loadCity = () => {
        getCityById(id)
            .then((response) => {
                setDeleted(response.data.isDeleted)
                setName(response.data.name)
                setCountry(response.data.country)
            }
            );

    };
    const update = async (e) => {
        e.preventDefault();
        const city = { name, country, isDeleted }
        await updateCity(id, city).then(
            (response) => {
                console.log(response)
                alert("Successful update");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }

        );
        navigate("/cityCrud");

    };
    const loadCountry = (countryId) => {
        getCountryById(countryId)
            .then((response) => {
                setCountry(response.data)
            }
            );
    };

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Update City</h2>
                    <form onSubmit={(e) => update(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" value={name} onChange={(e) => setName(e.target.value)} />
                            {/* <label htmlFor="Name">Country</label>
                            <select
                                className="form-control"
                                id="countryId"
                                onChange={(e) => { loadCountry(e.target.value) }}
                                defaultValue={country}
                            >
                                <option></option>
                                {
                                    countries.map((country1) => (
                                        <option key={country1.id} value={country1.id}>
                                            {country1.name}
                                        </option>
                                    ))
                                }
                            </select> */}
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/cityCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}