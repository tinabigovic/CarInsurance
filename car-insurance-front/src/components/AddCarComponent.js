import React, { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { getBrands, getBrandById } from '../services/BrandService';
import { setBrand, getModel, getModelsByBrand } from "../services/ModelService";
import { saveCar } from "../services/CarService"

export default function AddCar() {
    const [year, setYear] = useState('')
    const [model, setModel] = useState('')
    const [brandId, setBrandId] = useState('')
    const [brands, setBrands] = useState([])
    const [models, setModels] = useState([])

    const navigate = useNavigate();

    useEffect(() => {
        loadBrands(true)
    }, []);

    const loadBrands = (deleted) => {
        getBrands(deleted).then(
            (response) => {
                setBrands(response.data);
            }
        )
    };

    const getModels = (brandId) => {
        getModelsByBrand(brandId).then(
            (response) => { setModels(response.data); }
        )
    };

    const loadBrand = (brandId) => {
        if (brandId == 0) {
            setModels([]);
        } else {
            setBrandId(brandId)
            getModels(brandId)
        }
    };

    const loadModel = (modelId) => {
        getModel(modelId)
            .then((response) => {
                setModel(response.data)
            }
            );
    };

    const save = async (e) => {
        e.preventDefault();
        await setBrand(brandId, model).then(
            (response) => {
                setModel(response.data)
            }
        );
        const car = { year, model }
        await saveCar(car).then(
            (response) => {
                console.log(response)
                alert("Successful adding");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        )
        navigate("/carCrud");
        ;
    }

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add Car</h2>
                    <form onSubmit={(e) => save(e)}>
                        <div className="mb-3">
                            <label htmlFor="Year">Year</label>
                            <input type="number" className="form-control" name="year" value={year} onChange={(e) => setYear(e.target.value)} />
                        </div>

                        <div className="mb-3">
                            <label htmlFor="Name">Brand </label>
                            <select
                                className="form-control"
                                id="brandId"
                                onChange={(e) => { loadBrand(e.target.value) }}
                            >
                                <option></option>
                                {
                                    brands.map((brand1) => (
                                        <option key={brand1.id} value={brand1.id}>
                                            {brand1.name}
                                        </option>
                                    ))
                                }
                            </select>
                        </div>
                        <div className="mb-3">
                            <label htmlFor="Name">Model </label>
                            <select
                                className="form-control"
                                id="modelId"
                                onChange={(e) => { loadModel(e.target.value) }}
                            >
                                <option></option>
                                {
                                    models.map((model1) => (
                                        <option key={model1.id} value={model1.id}>
                                            {model1.name}
                                        </option>
                                    ))
                                }
                            </select>
                        </div>
                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/carCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}