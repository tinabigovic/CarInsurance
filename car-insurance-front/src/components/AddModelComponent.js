import { useState, useEffect } from "react";
import axios from 'axios';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { getBrands, getBrandById } from '../services/BrandService';
import { saveModel } from "../services/ModelService";

export default function AddModel() {
    const [brand, setBrand] = useState("")
    const [name, setName] = useState("")
    const [brands, setBrands] = useState([])
    const [years, setYears] = useState([])

    const navigate = useNavigate();

    useEffect(() => {
        loadBrands(true);
    }, []);

    const loadBrands = async (deleted) => {
        getBrands(deleted).then(
            (response) => { setBrands(response.data); }
        )
    };

    const save = async (e) => {
        e.preventDefault();
        const model = { name, brand, years }
        await saveModel(model).then(
            (response) => {
                console.log(response)
                alert("Successful adding");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        )
        navigate("/modelCrud");
    }

    const loadBrand = (brandId) => {
        getBrandById(brandId)
            .then((response) => {
                setBrand(response.data)
            }
            );
    };

    return (
        <div className="container">
            <div className="row">
                <div className="col-md-6 offset-md-3 border rounded p-4 mt-2 shadow">
                    <h2 className="text-center m-4">Add Model</h2>
                    <form onSubmit={save}>
                        <div className="mb-3">
                            <label htmlFor="Name">Name </label>
                            <input type="text" className="form-control" name="name" onChange={(e) => setName(e.target.value)} />
                        </div>
                        <div className="mb-3">
                            <label htmlFor="brand">Brand </label>
                            <select
                                className="form-control"
                                id="brandId"
                                onChange={(e) => loadBrand(e.target.value)}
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
                            <div className="mb-3">
                                <label htmlFor="year"> Years </label>
                                <input type="text" className="form-control" name="year" onChange={(e) => setYears(e.target.value)} />
                            </div>
                        </div>

                        <button className="btn btn-outline-primary" type="submit">Submit</button>
                        <Link className="btn btn-outline-danger mx-2" to="/modelCrud">Cancel</Link>
                    </form>
                </div>
            </div>
        </div>
    )
}