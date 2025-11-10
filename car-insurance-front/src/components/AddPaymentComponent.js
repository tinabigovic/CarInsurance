import { useState, useEffect } from "react"
import { allCardTypes } from "../services/PaymentService";
import "./styles.css";


export default function AddPayment(props) {

    const [showCheque, setCheque] = useState(false);
    const [showCard, serCard] = useState(false);
    const [showPay, setShowPay] = useState(false);
    const [showTrigger, setShowTrigger] = useState(false);

    const [cardTypes, setCardTypes] = useState([]);


    useEffect(() => {
        loadCardTypes();
    }, []);

    const loadCardTypes = async () => {
        await allCardTypes().then((response) => {
            setCardTypes(response.data);
        })
    }

    const saveBankPayment =async (e) => {
        e.preventDefault();
        let bank = {
            bankName: e.target.elements.bankName.value,
            transactionNo: e.target.elements.transactionNo.value
        }
        await props.savePay(2, bank, null, null);
    }

    const saveCardPayment = async (e) => {
        e.preventDefault();
        let card = {
            cardHolder: e.target.elements.cardHolder.value,
            cardNumber: e.target.elements.cardNumber.value,
            cardTypeId: e.target.elements.cardTypeId.value
        }
        await props.savePay(3,null, card, null);
    }

    const saveChequePayment = async (e) => {
        e.preventDefault();
        let cheque = {
            chequeNo: e.target.elements.chequeNumber.value,
            chequeDate: e.target.elements.chequeDate.value, 
        }
        await props.savePay(1,null, null, cheque);
    }

    function handleShowingComponent(flag) {
        if (flag === 0) {
            setShowTrigger(true);
            setCheque(true);
            setShowPay(false);
            serCard(false);
        } else if (flag === 1) {
            setShowTrigger(true);
            serCard(true);
            setShowPay(false);
            setCheque(false);
        } else if (flag == 2) {
            setShowTrigger(true);
            setShowPay(true);
            setCheque(false);
            serCard(false);
        }
    }


    function BoxContain() {
        return (
            <div>
                {showCheque && (
                    <div>
                        <form onSubmit={(e) => saveChequePayment(e)}>
                            Cheque number:
                            <input type="text" className="form-control" name="chequeNumber" />
                            Cheque date:
                            <input type="date" pattern="yyyy-MM-dd" className="form-control" name="chequeDate" />
                            <br></br>
                            <button className="btn btn-outline-primary" type="submit">Pay</button>
                        </form>
                    </div>)}
                {showCard && (
                    <form onSubmit={(e) => saveCardPayment(e)}>
                        Card holder:
                        <input type="text" className="form-control" name="cardHolder"  />
                        Card number:
                        <input type="number" className="form-control" name="cardNumber"  />
                        Card type:
                        <select
                            className="form-control"
                            name="cardTypeId"
                            id="cardTypeId"
                        >
                            <option></option>
                            {
                                cardTypes.map((cardTypes1) => (
                                    <option key={cardTypes1.id} value={cardTypes1.id}>
                                        {cardTypes1.name}
                                    </option>
                                ))
                            }
                        </select>
                        <br></br>
                        <button className="btn btn-outline-primary" type="submit" >Pay</button>
                    </form>)}
                {showPay && (
                    <form onSubmit={(e) => saveBankPayment(e)}>
                    
                        Bank name:
                        <input type="text" className="form-control" name="bankName" 
                         />
                        Transaction number:
                        <input type="number" className="form-control" name="transactionNo" 
                        />
                        <br></br>
                        <button className="btn btn-outline-primary" type="submit" >Pay</button>
                        </form>
                    )}
                    
            </div>
        )
    }

    const[choosedButton, setChoosedButton] = useState(null);

    return (
        <div>
            <br></br>
            <div align="center">
                <button onClick={() => handleShowingComponent(0)} 
                className={`clickableImage ${choosedButton === 1 ? 'active' : ''}`}>
                    <img src={require('../resources/cheque2.png')} width="150px" /></button>
                <button onClick={() => handleShowingComponent(1)} 
                className={`clickableImage ${choosedButton === 1 ? 'active' : ''}`}>
                    <img src={require('../resources/card.png')} width="150px" /></button>
                <button onClick={() => handleShowingComponent(2)} 
                className={`clickableImage ${choosedButton === 1 ? 'active' : ''}`}>
                    <img src={require('../resources/bank.png')} width="150px" /></button>
            </div>
            {showTrigger && <BoxContain />}
        </div>
    )
}