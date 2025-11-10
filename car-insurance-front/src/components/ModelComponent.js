import React, { useState, useEffect } from 'react'
import { Link, useParams } from 'react-router-dom';
import ModelService from '../services/ModelService';
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';
import { restoreModel, deleteModel, getModels } from "../services/ModelService";

export default function ModelCrud() {

    const [models, setModels] = useState([]);

    useEffect(() => {
        loadModels(true);
    }, []);

    const loadModels = (deleted) => {
        getModels(deleted).then(
            (response) => { setModels(response.data) }
        )
    };

    const modelDelete = async (id) => {
        await deleteModel(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );;
        loadModels(true);
    }

    const modelRestore = async (id) => {
        await restoreModel(id);
        loadModels(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addModel">+Add model</Link>
                <table className='table'>
                    <thead>
                        <tr>
                            <th scope="col">id</th>
                            <th scope="col">Name</th>
                            <th scope="col">Brand</th>
                            <th scope="col">years</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            models.map((model) => (
                                <tr key={model.id}>
                                    <td>{model.id}</td>
                                    <td>{model.name}</td>
                                    <td>
                                        {model.brand.isDeleted === "true" ? (
                                            <p className="text-danger">{model.brand.name}</p>
                                        ) : (
                                            <p> {model.brand.name} </p>
                                        )}
                                    </td>
                                    <td>{model.years}</td>
                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editModel/${model.id}`}>Edit</Link>
                                        {model.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => modelRestore(model.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => modelDelete(model.id)}
                                            >Delete</button>
                                        )}
                                    </td>
                                </tr>
                            )

                            )
                        }
                    </tbody>
                </table>
            </div>
        </div>
    )

}