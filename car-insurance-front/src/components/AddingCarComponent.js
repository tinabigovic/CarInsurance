import { useState, useEffect } from "react"
import { getBrands } from '../services/BrandService';
import { getModelsByBrand, getCarsByModel } from "../services/ModelService";
import { carGetById } from "../services/CarService"

export default function AddingCarComponent(props) {

    const [cars, setCars] = useState([]);
    const [brands, setBrands] = useState([])
    const [brandId, setBrandId] = useState('')
    const [models, setModels] = useState([])
    const [car, setCar] = useState('')
    const [carId, setCarId] = useState('')
    const [review, setReview] = useState(false)
    const [licenceNum,setLicenceNum] = useState('')

    useEffect(() => {
        loadBrands(true)
    }, []);


    const getModels = (brandId) => {
        getModelsByBrand(brandId).then(
            (response) => { setModels(response.data); }
        )
    };

    const loadBrands = (deleted) => {
        getBrands(deleted).then(
            (response) => {
                setBrands(response.data);
            }
        )
    };

    const loadModel = (brandId) => {
        if (brandId == 0) {
            setModels([]);
        } else {
            setBrandId(brandId)
            getModels(brandId)
        }
    };

    const getCars =async (modelId) => {
        await getCarsByModel(modelId).then(
            (response) => { setCars(response.data); }
        )
    };

    const loadYears = (modelId) => {
        if (modelId == 0) {
            setCars([]);
        } else {
            getCars(modelId)
        }
    };

    const handleClick = async (event) => {
        event.preventDefault();
         await carGetById(carId).then((response) => {
            setCar(response.data);
        });
        setReview(true)
    }

    const saveCarProposal = (e) => {
        e.preventDefault();
        props.sendCarInfo(licenceNum,car.id);
    }

    return (
        <div>
            <br />
            <form onSubmit={(e) => saveCarProposal(e)}>
                <div className="mb-3">
                    <label htmlFor="Name">Brand </label>
                    <select
                        className="form-control"
                        id="brandId"
                        onChange={(e) => { loadModel(e.target.value) }}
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
                        onChange={(e) => { loadYears(e.target.value) }}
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
                <div className="mb-3">
                    <label htmlFor="Name">Year </label>
                    <select
                        className="form-control"
                        id="modelId"
                        onChange={(e) => { setCarId(e.target.value) }}
                    >
                        <option></option>
                        {
                            cars.map((cars1) => (
                                <option key={cars1.id} value={cars1.id}>
                                    {cars1.year}
                                </option>
                            ))
                        }
                    </select>
                </div>
                <button className="btn btn-outline-primary" onClick={handleClick}>Add car</button>
            {review &&
                <div>
                    <br></br>
                    <h3>Car</h3>
                    <i>Brand: </i><p>{car.model.brand.name}</p>
                    <i>Model: </i><p>{car.model.name}</p>
                    <i>Year: </i><p>{car.year}</p>
                    <i>Licence number: </i>
                    <input className="form-control" type="text" onChange={(e) => setLicenceNum(e.target.value)}></input><br></br>
                    <button className="btn btn-outline-primary" type="submit">Submit</button>
                </div>
            }
            </form>
        </div>
    )
}