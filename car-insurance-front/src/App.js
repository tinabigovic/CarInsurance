import React from "react";
import "./App.css";
import Navbar from "./components/Navbar";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Login from "./pages/login";
import AllProposals from "./pages/allProposals";
import ModelCrud from "./pages/modelCrud";
import CarCrud from "./pages/carCrud";
import BrandCrud from "./pages/brandCrud";

import AddCar from "./components/AddCarComponent";
import AddBrand from "./components/AddBrandComponent";
import AddModel from "./components/AddModelComponent";
import AddressCrud from "./pages/addressCrud";
import CityCrud from "./pages/cityCrud";
import CountryCrud from "./pages/countryCrud";
import AddProposal from "./pages/addProposal";
import EditModel from "./components/EditModelComponent";

import "../node_modules/bootstrap/dist/css/bootstrap.min.css";
import EditBrand from "./components/EditBrandComponent";
import EditCar from "./components/EditCarComponent";
import AddCountry from "./components/AddCountryComponent";
import EditCountry from "./components/EditCountryComponent"
import AddCity from "./components/AddCityComponent";
import EditCity from "./components/EditCityComponent";
import AddAddress from "./components/AddAddressComponent";
import EditAddress from "./components/EditAddressComponent"

function App() {
  return (
    <Router>
      <Navbar />
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/allProposals" element={<AllProposals />} />
        <Route path="/carCrud" element={<CarCrud />} />
        <Route path="/modelCrud" element={<ModelCrud />} />
        <Route path="/brandCrud" element={<BrandCrud />} />
        <Route path="/addressCrud" element={<AddressCrud />} />
        <Route path="/cityCrud" element={<CityCrud />} />
        <Route path="/countryCrud" element={<CountryCrud />} />
        <Route path="/login" element={<Login />} />
        <Route path="/addCar" element={<AddCar />} />
        <Route path="/addBrand" element={<AddBrand />} />
        <Route path="/addModel" element={<AddModel />} />
        <Route path="/editBrand/:id" element={<EditBrand />} />
        <Route path="/editModel/:id" element={<EditModel />} />
        <Route path="/editCar/:id" element={<EditCar />} />
        <Route path="/addCountry" element={<AddCountry />} />
        <Route path="/addProposal" element={<AddProposal />} />
        <Route path="/editCountry/:id" element={<EditCountry />} />
        <Route path="/addCity" element={<AddCity />} />
        <Route path="/editCity/:id" element={<EditCity />} />
        <Route path="/addAddress" element={<AddAddress />} />
        <Route path="/editAddress/:id" element={<EditAddress />} />
      </Routes>

    </Router>
  );
}

export default App;
