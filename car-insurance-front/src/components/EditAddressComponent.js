import React, { useState, useEffect, useReducer } from 'react'
import { Link, useNavigate, useParams } from 'react-router-dom';
import { getCountries, getCitiesByCountry } from "../services/CountryService";
import { getZipsByCiti, getCityById, setContry } from '../services/CityService';
import { getZipById } from "../services/ZipService";
import { getAddressById, updateAddress } from '../services/AddressService';

export default function EditAddressComponent() {

    const [street, setStreet] = useState('')
    const [streetNumber, setStreetNumber] = useState('')
    const [city, setCity] = useState('')
    const [idCountry, setIdCountry] = useState('')
    const [zip, setZip] = useState('')
    const [isDeleted, setDeleted] = useState('')

    const [countries, setCountries] = useState([])
    const [cities, setCities] = useState([])
    const [zips, setZips] = useState([])

    const { id } = useParams();

    let updateCountry = 0;

    const navigate = useNavigate();

    useEffect(() => {
        loadAddress(id)
        getcountries(true)
    }, []);

    const loadAddress = (idAddress) => {
        getAddressById(idAddress).then(
            (response) => {
                setStreet(response.data.street);
                setStreetNumber(response.data.streetNumber);
                setCity(response.data.city);
                setZip(response.data.zip);
                setIdCountry(response.data.city.country.idCountry);
                setDeleted(response.data.isDeleted);
            });
    }

    const getcountries = async (deleted) => {
        await getCountries(deleted).then((response) => {
            setCountries(response.data);
        });
    };

    const getCities = async (countryId) => {
        await getCitiesByCountry(countryId)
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
            updateCountry = 1;
        }

    };

    const getZips = (cityId) => {
        getZipsByCiti(cityId)
            .then((response) => {
                setZips(response.data)
            }
            );
    };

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

    const addressUpdate = async (e) => {
        e.preventDefault();

        if (updateCountry == 1) {
            await setContry(idCountry, city).then(
                (response) => {
                    setCity(response.data)
                });
        }

        const address = { street, streetNumber, zip, city, isDeleted }
        await updateAddress(id, address).then(
            (response) => {
                console.log(response)
                alert("Successful update");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        navigate("/addressCrud");
    }

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Edit Address</h2>
                    <form onSubmit={(e) => addressUpdate(e)}>
                        <div className="mb-3">
                            <label htmlFor="street">Street</label>
                            <input type="text" className="form-control" name="street" value={street} onChange={(e) => setStreet(e.target.value)} />
                        </div>
                        <div className="mb-3">
                            <label htmlFor="streetNum">Street number</label>
                            <input type="number" className="form-control" name="streetNumber" value={streetNumber} onChange={(e) => setStreetNumber(e.target.value)} />
                        </div>

                        <div className="mb-3">
                            <label htmlFor="Name">Country </label>
                            <select
                                className="form-control"
                                id="countryId"
                                onChange={(e) => { loadCountry(e.target.value) }}
                                defaultValue={idCountry}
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
                        {/* <div className="mb-3">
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
                        </div> */}
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/addressCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}