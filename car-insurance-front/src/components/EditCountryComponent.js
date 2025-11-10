import axios from "axios";
import { useEffect } from "react";
import { Link, useNavigate, useParams } from "react-router-dom"
import React, { useState } from "react";
import { getCountryById, updateCountry } from "../services/CountryService";

export default function EditCountry() {
    const [name, setName] = useState('')
    const [isDeleted, setDeleted] = useState('')
    const { id } = useParams();
    const navigate = useNavigate();

    useEffect(() => {
        loadCountry();
    });

    const loadCountry = async () => {
        await getCountryById(id)
            .then((response) => {
                setDeleted(response.data.isDeleted)
            }
            );
    };

    const update = async (e) => {
        e.preventDefault();
        const country = { name, isDeleted }
        await updateCountry(id, country)
            .then((response) => {
                console.log(response)
                alert("Successful update");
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
                    <h2 className="text-center m-4">Update Country</h2>
                    <form onSubmit={(e) => update(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" onChange={(e) => setName(e.target.value)} />
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/countryCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}