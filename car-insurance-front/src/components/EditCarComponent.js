import axios from "axios";
import { useEffect } from "react";
import { Link, useNavigate, useParams } from "react-router-dom"
import React, { useState } from "react";
import { ca } from "date-fns/locale";
import { getBrands, getBrandById } from '../services/BrandService';
import { setBrand, getModel, getModelsByBrand } from "../services/ModelService";
import { updateCar, carGetById } from "../services/CarService"


export default function EditCar() {

    const [year, setYear] = useState('')
    //  const[brand, setBrand] = useState('')
    const [model, setModel] = useState('')
    const [brandId, setBrandId] = useState('')
    const [isDeleted, setDeleted] = useState('')

    const [brands, setBrands] = useState([])
    const [models, setModels] = useState([])

    const { id } = useParams();
    const navigate = useNavigate();

    let updateBrand = 0;

    useEffect(() => {
        loadCar(id)
        loadBrands(true)
    }, []);

    const loadBrands = async (deleted) => {
        getBrands(deleted).then(
            (response) => { setBrands(response.data) }
        )
    };


    const loadCar = async (idCar) => {
        carGetById(idCar)
            .then((response) => {
                setModel(response.data.model);
                setBrandId(response.data.model.brand.idBrand);
                setYear(response.data.year);
                setDeleted(response.data.isDeleted);
            }
            );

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
            updateBrand = 1;
        }
    };

    const loadModel = (modelId) => {
        getModel(modelId)
            .then((response) => {
                setModel(response.data)
            }
            );
    };


    const update = async (e) => {
        e.preventDefault();

        if (updateBrand == 1) {
            await setBrand(brandId, model).then(
                (response) => {
                    setModel(response.data)
                }
            );
        }

        const car = { year, model, isDeleted }
        await updateCar(id, car).then(
            (response) => {
                console.log(response)
                alert("Successful update");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }

        );
        navigate("/carCrud");

    };



    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Edit Car</h2>
                    <form onSubmit={(e) => update(e)}>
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