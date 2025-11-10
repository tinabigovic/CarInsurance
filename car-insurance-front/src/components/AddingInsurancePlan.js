import React, { useState } from "react";
import { showBasicPlans, showPremiumPlans } from "../services/InsurancePlanService";
import "./styles.css";


const CardInsurancePlan = ({ id, name, totalPrice, items }) => {

    const [isClicked, setIsClicked] = useState(false);
    // const [selectedPlan, setSelectedPlan] = useState('');

    const toggleClick = () => {
        setIsClicked(!isClicked);
        // setSelectedPlan(id);
    };

    return (
        <div className={`card ${isClicked ? 'clicked' : ''}`} onClick={toggleClick}>
            <div className="card-body">
                <h3 className="card-title">{name}</h3>
                <p className="card-text">Total price: {totalPrice}</p>
                <h4>Insurance items:</h4>
            </div>
        </div>
    );
};

function AddingInsurancePlan(props: AddingSubscriberProps) {

    // cardinsuranceplan
    const [isClicked, setIsClicked] = useState(false);
    const [selectedPlanId, setSelectedPlanId] = useState('');

    const toggleClick = async (id) => {
        setIsClicked(!isClicked);
        if (selectedPlanId == id) {
            setSelectedPlanId(0);
        } else {
            setSelectedPlanId(id);
        }
        await console.log(selectedPlanId);
    };

    // addinginsuranceplan
    const [isOpen, setIsOpen] = useState(false);
    const [basicPlans, setBasicPlans] = useState([]);
    const [premiumPlans, setPremiumPlans] = useState([]);
    const [plansToShow, setPlansToShow] = useState([]);
    // selectovan plan
    const [selectedPlan, setSelectedPlan] = useState([]);
    // flag koji se tip planova pokazuje
    const [isBasic, setIsBasic] = useState(false);
    // polja se setuju
    const [percentage, setPercentage] = useState('');
    const [itemId, setItemId] = useState(0);

    function setFranchiseToItem(percentage, itemId) {
        if (!isNaN(percentage)) { // proveravamo da li je uneta vrednost broj
            setPercentage(percentage);
            setItemId(itemId);
        } else {
            alert("Numbers allowed only.")
        }
    }


    function showBasic(event) {
        showBasicPlans().then((response) => {
            setBasicPlans(response.data);
            setPlansToShow(response.data);
            setIsBasic(true);
        });
    }

    function showPremium(event) {
        showPremiumPlans().then((response) => {
            setPremiumPlans(response.data);
            setPlansToShow(response.data);
            setIsBasic(false);
        });
    }

    const handleSubmit = async () => {
        if (selectedPlanId == 0) {
            alert("Please choose insurance plan.")
        } else {
            // pozovi metod iz AddProposalComponent-e
            await props.setFranchiseToItem(percentage, itemId, selectedPlanId);
        }
    }

    // za senku iza dugmeta
    const [choosedButton, setChoosedButton] = useState(null);

    return (
        <div className="text-center">
            <br />
            <br />
            <div align="center">
                <button onClick={() => { showBasic(); setChoosedButton(1); }}
                    className={`clickableImage ${choosedButton === 1 ? 'active' : ''}`}>
                    <img src={require('../resources/basicplan.png')} width="200px" /></button>
                <button onClick={() => { showPremium(); setChoosedButton(0); }}
                    className={`clickableImage ${choosedButton === 0 ? 'active' : ''}`}>
                    <img src={require('../resources/premiumplan.png')} width="200px" /></button>
            </div>
            <div className="container">
                <button type="button" className="btn btn-primary float-end" onClick={handleSubmit}>Add plan</button>
            </div>
            <br />
            <br />
            <div className="container">
                {plansToShow.map((plan) => (
                    <div key={plan.id}>
                        <div className={`card-body card ${isClicked ? 'clicked' : ''}`} onClick={() => toggleClick(plan.id)}
                            style={{
                                borderColor: isClicked ? 'blue' : '',
                                borderWidth: isClicked ? '0.15em' : '',
                            }}
                        >
                            <h3 className="card-title">{plan.name}</h3>
                            <p className="card-text">Total price: {plan.totalAmount}</p>
                            <h4>Insurance items:</h4>
                            <ul>
                                <table className="table border shadow">
                                    <thead>
                                        <tr>
                                            <th scope="col">Id</th>
                                            <th scope="col">Name</th>
                                            <th scope="col">Franchise percentage</th>
                                            <th scope="col">Optional</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        {plan.insuranceItems.map((item) => (
                                            <tr key={item.id}
                                                style={item.optional ? { backgroundColor: '#EFEEE2' } : null}
                                            >
                                                <td> {item.id}</td>
                                                <td> {item.name}</td>
                                                <td>
                                                    <input type="number"
                                                        name="franchisePercentage"
                                                        defaultValue={item.franchisePercentage}
                                                        readOnly={item.optional && !isBasic ? false : true}
                                                        onChange={(e) => { setFranchiseToItem(e.target.value, item.id) }}
                                                    />
                                                </td>
                                                <td> {String(item.optional)}</td>
                                            </tr>
                                        ))}
                                    </tbody>
                                </table>
                            </ul>
                        </div>
                    </div>
                ))}
            </div>
        </div >
    );
}

export default AddingInsurancePlan;
