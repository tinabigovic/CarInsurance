import { useState, useEffect } from "react";
import { getCountries, getCitiesByCountry } from "../services/CountryService";
import { getAddressesByCityId } from "../services/AddressService";
import AddingAddressProps from "./interfaces/AddingAddressProps.ts";

function AddressSettingSubs(props: AddingAddressProps) {

    // promenljive u kojima cuvam sta je odabrano:
    const [countryId, setCountryId] = useState('');
    const [cityId, setCityId] = useState('');
    const [address, setAddress] = useState('');
    const [countries, setCountries] = useState([]);
    const [cities, setCities] = useState([]);
    const [addresses, setAddresses] = useState([]);

    useEffect(() => {
        getCountries(true).then((response) => {
            setCountries(response.data);
        });
    }, []);

    const getAddresses = (cityId) => {
        getAddressesByCityId(cityId).then((response) => {
            setAddresses(response.data);
        })
    }

    const cityClickHandler = (cityId) => {
        // ako je lista prazna, setuj adrese na praznu listu:
        if (cityId == 0) {
            setAddresses([]);
        }
        // postavi CityId
        setCityId(cityId);
        // dobavi adrese naspram city id-ja
        getAddresses(cityId);
    }

    const getCities = (countryId) => {
        getCitiesByCountry(countryId).then((response) => {
            setCities(response.data);
        })
    }

    const countriesClickHandler = (countryId) => {
        // get cities by country id
        // ako je countryId = 0, setuj listu gradova na praznu listu
        if (countryId == 0) {
            setCities([]);
        }
        // postavi countryId
        setCountryId(countryId);
        // dobavi gradove na osnovu id-ja drzave
        getCities(countryId);

    }

    // kada izabere adresu, id adrese se salje NewSubscriber komponenti
    const addressClickHandler = (e) => {
        console.log(e.target.value);
        console.log(addresses);
        var address = addresses.find(a => a.id == e.target.value)
        console.log(address);
        if (address.id != 0) {
            setAddress(address);
        }
        // proveriti da li je korisnik nesto vratio "select value"
        if (address.id != 0 && countryId != 0 && cityId != 0) {
            props.setAddressToSubscriber(address);
        } else {
            alert("Please fill in address fields.");
        }
    }


    return (
        <div className="row">
            <div className="col-sm-4">
                <label htmlFor="date">Countries</label>
                <select
                    className="form-control"
                    id="countryId"
                    onChange={(e) => { countriesClickHandler(e.target.value) }}
                >
                    <option value="0">Please choose country</option>
                    {countries.map((country2) => (
                        <option value={country2.id} key={country2.id}>
                            {country2.name}
                        </option>
                    ))}
                    ;
                </select>
            </div>
            <div className="col-sm-4">
                <label htmlFor="date">City</label>
                <select
                    className="form-control"
                    id="cityId"
                    onChange={(e) => { cityClickHandler(e.target.value) }}
                >
                    <option value="0">Please choose city</option>
                    {cities.map((city) => (
                        <option value={city.id} key={city.id}>
                            {city.name}
                        </option>
                    ))}
                    ;
                </select>
            </div>
            <div className="col-sm-4">
                <label htmlFor="date">Address</label>
                <select
                    className="form-control"
                    onChange={(e) => { addressClickHandler(e) }}
                >
                    <option value="">Please choose address</option>
                    {addresses.map((address) => (
                        <option key={address.id} value={address.id}>
                            {address.street} {address.streetNumber} - ZIP: {address.zip.zipNumber}
                        </option>
                    ))}
                    ;
                </select>
                <p id="addressDetails"></p>
            </div>
            <div>
            </div>
        </div>
    )
}
export default AddressSettingSubs;