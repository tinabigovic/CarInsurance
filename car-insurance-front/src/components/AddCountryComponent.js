import React, { useState } from "react";
import axios from 'axios';
import { async } from 'q';
import { Link, useNavigate, useParams } from "react-router-dom";
import { saveCountry } from "../services/CountryService";
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';

export default function AddCountry() {
    const [name, setName] = useState('')

    const navigate = useNavigate();

    const save = async (e) => {
        e.preventDefault();
        const country = { name }
        await saveCountry(country).then(
            (response) => {
                console.log(response)
                alert("Successful adding");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        navigate("/countryCrud");

    };

    return (

        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add Country</h2>
                    <form onSubmit={(e) => save(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" value={name} onChange={(e) => setName(e.target.value)} />
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/CountryCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>


    )
}