import { useState, useEffect } from "react";
import axios from 'axios';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { getCountries, getCountryById } from "../services/CountryService";
import { saveCity } from '../services/CityService';

export default function AddCity() {
    const [country, setCountry] = useState("")
    const [name, setName] = useState("")
    const [countries, setCountries] = useState([])

    const navigate = useNavigate();

    useEffect(() => {
        loadContries(true);
    }, []);

    const loadContries = async (deleted) => {
        getCountries(deleted).then((response) => {
            setCountries(response.data);
        });
    };

    const loadCountry = async (countryId) => {
        await getCountryById(countryId)
            .then((response) => {
                setCountry(response.data)
            }
            );
    };

    const saveCountry = async (e) => {
        e.preventDefault();
        const city = { name, country }
        await saveCity(city).then(
            (response) => {
                console.log(response)
                alert("Successful adding");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        navigate("/cityCrud");
    }

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add City</h2>
                    <form onSubmit={saveCountry}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" onChange={(e) => setName(e.target.value)} />
                        </div>
                        <div className="mb-3">
                            <label htmlFor="Name">Country </label>
                            <select
                                className="form-control"
                                id="countryId"
                                onChange={(e) => { loadCountry(e.target.value) }}

                            >
                                <option></option>
                                {
                                    countries.map((country1) => (
                                        <option key={country1.id} value={country1.id}>
                                            {country1.name}
                                        </option>
                                    ))
                                }
                            </select>
                        </div>

                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/cityCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}