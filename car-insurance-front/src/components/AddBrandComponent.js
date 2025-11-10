import React, { useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';
import { saveBrand } from '../services/BrandService';

export default function AddBrand() {

    const [name, setName] = useState('')

    const navigate = useNavigate();

    const save = async (e) => {
        e.preventDefault();
        const brand = { name }
        await saveBrand(brand).then(
            (response) => {
                alert("Successful adding");
            }, (error) => {
                alert("Operation failed");
            }
        );
        navigate("/brandCrud");

    };

    return (

        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add Brand</h2>
                    <form onSubmit={(e) => save(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" value={name} onChange={(e) => setName(e.target.value)} />
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/brandCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>


    )
}