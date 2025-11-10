import React, { useState, useEffect, useReducer } from 'react'
import { async } from 'q';
import { Link } from 'react-router-dom';
import { getAddresses, deleteAddress, restoreAddress } from '../services/AddressService';


export default function AddresCrud() {
    const [addresses, setAddresses] = useState([]);

    useEffect(() => {
        loadAddresses(true);

    }, []);

    const loadAddresses = async (deleted) => {
        getAddresses(deleted).then((response) => {
            setAddresses(response.data);
        });
    };


    const addressDelete = async (id) => {
        await deleteAddress(id).then(
            (response) => {
                console.log(response)
                alert("Successful deletion");
            }, (error) => {
                console.log(error);
                alert("Operation failed");
            }
        );
        loadAddresses(true);
    }

    const addressRestore = async (id) => {
        await restoreAddress(id);
        loadAddresses(true);
    }

    return (
        <div className='container'>
            <div className='py-4'>
                <Link className='btn btn-outline-primary' to="/addAddress"><b>+</b>Add Address</Link>
                <table className='table'>
                    <thead>
                        <tr>
                            <th scope="col">Id</th>
                            <th scope="col">Street</th>
                            <th scope="col">Street Number</th>
                            <th scope="col">Country</th>
                            <th scope="col">City</th>
                            <th scope="col">Zip</th>
                            <th scope="col">Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            addresses.map((address) => (
                                <tr key={address.id}>
                                    <td>{address.id}</td>
                                    <td>{address.street}</td>
                                    <td>{address.streetNumber}</td>
                                    <td>
                                        {address.city.country.isDeleted == "true" ? (
                                            <p className="text-danger">{address.city.country.name}</p>
                                        ) : (
                                            <p> {address.city.country.name} </p>
                                        )
                                        }
                                    </td>
                                    <td>
                                        {address.city.isDeleted == "true" ? (
                                            <p className="text-danger">{address.city.name}</p>
                                        ) : (
                                            <p> {address.city.name} </p>
                                        )
                                        }
                                    </td>
                                    <td>{address.zip.zipNumber}</td>

                                    <td>
                                        <Link className="btn btn-primary mx-2" to={`/editAddress/${address.id}`}>Edit</Link>
                                        {address.isDeleted === "true" ? (
                                            <button className="btn btn-secondary"
                                                onClick={() => addressRestore(address.id)}
                                            >Restore</button>
                                        ) : (
                                            <button className="btn btn-danger mx-2"
                                                onClick={() => addressDelete(address.id)}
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
