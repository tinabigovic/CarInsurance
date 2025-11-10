import axios from "axios";
import { useEffect } from "react";
import { Link, useNavigate, useParams } from "react-router-dom"
import React, { useState } from "react";
import { getBrandById } from '../services/BrandService';
import { getModel, updateModel } from "../services/ModelService";
import { getBrands } from '../services/BrandService';

export default function EditBrand() {

    const [name, setName] = useState('')
    const [isDeleted, setDeleted] = useState('')
    const [brand, setBrand] = useState('')
    const [years, setYears] = useState('')
    const [brands, setBrands] = useState([])
    const { id } = useParams();

    const navigate = useNavigate();

    useEffect(() => {
        loadModel()
        loadBrands(true);
    }, []);

    const loadBrands = async (deleted) => {
        await getBrands(deleted).then(
            (response) => { setBrands(response.data); }
        )
    };

    const loadModel = async () => {
        await getModel(id).then
            ((response) => {
                setName(response.data.name)
                setBrand(response.data.brand)
                setYears(response.data.years)
                setDeleted(response.data.isDeleted)
            }
            );

    };

    const update = async (e) => {
        e.preventDefault();
        const model = { name, brand, years, isDeleted }
        await updateModel(id, model).then(
            (response) => {
                console.log(response)
                alert("Successful update");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }

        );
        navigate("/modelCrud");
    };

    const loadBrand = async (brandId) => {
        await getBrandById(brandId).then(
            (response) => {
                setBrand(response.data)
            }
        );
    }

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Update Model</h2>
                    <form onSubmit={(e) => update(e)}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" value={name} onChange={(e) => setName(e.target.value)} />
                        </div>
                        <div className="mb-3">
                            {/* <label htmlFor="Name">Brand</label>
                            <select
                                className="form-control"
                                id="brandId"
                                defaultValue={brand}
                                onChange={(e) => loadBrand(e.target.value)}>
                                <option></option>
                                {
                                    brands.map((brand1) => (
                                        <option key={brand1.id} value={brand1.id}>
                                            {brand1.name}
                                        </option>
                                    ))
                                }
                            </select> */}
                        </div>
                        <div className="mb-3">
                            <label htmlFor="year"> Years </label>
                            <input type="text" className="form-control" name="year" value={years} onChange={(e) => setYears(e.target.value)} />
                        </div>

                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/modelCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}