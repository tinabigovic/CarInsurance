import React, { useState, useEffect } from 'react'
import { Link } from 'react-router-dom';
import { getBrands, deleteBrand, restoreBrand } from '../services/BrandService';
import createUtilityClassName from 'react-bootstrap/esm/createUtilityClasses';

export default function BarndCrud() {

    const [brands, setBrands] = useState([]);

    useEffect(() => {
        loadBrands(true);
    }, []);

    const loadBrands = (deleted) => {
        getBrands(deleted).then(
            (response) => { setBrands(response.data) }
        )
    };

    const brandDelete = async (id) => {
        await deleteBrand(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        loadBrands(true);

    }

    const brandRestore = async (id) => {
        await restoreBrand(id);
        loadBrands(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addBrand">+Add brand</Link>
                <table className='table'>
                    <thead>
                        <tr>
                            <th scope="col">Id</th>
                            <th scope="col">Name</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            brands.map((brand) => (
                                <tr key={brand.id}>
                                    <td>{brand.id}</td>
                                    <td>{brand.name}</td>
                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editBrand/${brand.id}`}>Edit</Link>
                                        {brand.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => brandRestore(brand.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => brandDelete(brand.id)}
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