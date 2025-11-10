import React, { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { getCountries, deleteCountry, saveCountry, getCountryById, updateCountry, getCitiesByCountry } from "../services/CountryService";
import { getZipsByCiti, getCityById, setContry } from '../services/CityService';
import { getZipById } from "../services/ZipService";
import { saveAddress } from '../services/AddressService';

export default function AddBrand() {
    const [street, setStreet] = useState('')
    const [streetNumber, setStreetNum] = useState('')
    const [country, setCountry] = useState('')
    const [city, setCity] = useState('')
    const [zip, setZip] = useState('')
    const isDeleted = 'false';
    const [countries, setCountries] = useState([])
    const [cities, setCities] = useState([])
    const [zips, setZips] = useState([])
    const [idCountry, setIdCountry] = useState('')

    const navigate = useNavigate();

    useEffect(() => {
        getcountries(true)
    }, [{ countries }]);

    const getcountries = (deleted) => {
        getCountries(deleted).then((response) => {
            setCountries(response.data);
        });
    };

    const getCities = (countryId) => {
        getCitiesByCountry(countryId)
            .then((response) => {
                setCities(response.data)
            }
            );
    }

    const loadCountry = (countryId) => {
        if (countryId == 0) {
            setCities([]);
        } else {
            setIdCountry(countryId)
            getCities(countryId)
        }

    };

    const getZips = (cityId) => {
        getZipsByCiti(cityId)
            .then((response) => {
                setZips(response.data)
            }
            );
    }

    const loadCity = (cityId) => {
        getCityById(cityId)
            .then((response) => {
                setCity(response.data)
            });
        getZips(cityId)
    };

    const loadZip = (zipId) => {
        getZipById(zipId)
            .then((response) => {
                setZip(response.data)
            });
    };

    const addressSave = async (e) => {
        e.preventDefault();
        await setContry(idCountry, city).then(
            (response) => {
                setCity(response.data)
            });
        const address = { street, streetNumber, zip, city }
        await saveAddress(address).then(
            (response) => {
                alert("Successful adding");
            }, (error) => {
                alert("Operation failed");
            }
        )
        navigate("/addressCrud");

    }

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add Address</h2>
                    <form onSubmit={(e) => addressSave(e)}>
                        <div className="mb-3">
                            <label htmlFor="street">Street</label>
                            <input type="text" className="form-control" name="street" value={street} onChange={(e) => setStreet(e.target.value)} />
                        </div>
                        <div className="mb-3">
                            <label htmlFor="streetNum">Street number</label>
                            <input type="number" className="form-control" name="streetNumber" value={streetNumber} onChange={(e) => setStreetNum(e.target.value)} />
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
                        <div className="mb-3">
                            <label htmlFor="Name">City </label>
                            <select
                                className="form-control"
                                id="cityId"
                                onChange={(e) => { loadCity(e.target.value) }}
                            >
                                <option></option>
                                {
                                    cities.map((city1) => (
                                        <option key={city1.id} value={city1.id}>
                                            {city1.name}
                                        </option>
                                    ))
                                }
                            </select>
                        </div>
                        <div className="mb-3">
                            <label htmlFor="Name">Zip </label>
                            <select
                                className="form-control"
                                id="zipId"
                                onChange={(e) => { loadZip(e.target.value) }}
                            >
                                <option></option>
                                {
                                    zips.map((zip1) => (
                                        <option key={zip1.id} value={zip1.id}>
                                            {zip1.zipNumber}
                                        </option>
                                    ))
                                }
                            </select>
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/addressCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}