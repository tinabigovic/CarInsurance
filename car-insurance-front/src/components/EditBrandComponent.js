import axios from "axios";
import { useEffect } from "react";
import { Link, useNavigate, useParams } from "react-router-dom"
import React, { useState } from "react";
import { getBrandById, updateBrand } from '../services/BrandService';


export default function EditBrand() {

    const [name, setName] = useState('')
    const [isDeleted, setDeleted] = useState('')
    const { id } = useParams();

    const navigate = useNavigate();

    useEffect(() => {
        loadBrand();
    });

    const loadBrand = async () => {
        await getBrandById(id)
            .then((response) => {
                setDeleted(response.data.isDeleted)
            }
            );

    };

    const update = async (e) => {
        e.preventDefault();
        const brand = { name, isDeleted }
        await updateBrand(id, brand).then(
            (response) => {
                console.log(response)
                alert("Successful update");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        navigate("/brandCrud");
    };



    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Update Brand</h2>
                    <form onSubmit={(e) => update(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" onChange={(e) => setName(e.target.value)} />
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/brandCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}