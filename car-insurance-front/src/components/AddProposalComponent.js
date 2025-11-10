import React, { useState, useEffect } from "react";
import Box from "@mui/material/Box";
import Stepper from "@mui/material/Stepper";
import Step from "@mui/material/Step";
import StepLabel from "@mui/material/StepLabel";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
import AddingSubscriber from "./AddingSubscriber";
import { getEmptyProposal, addSubscriberToProposal } from "../services/ProposalService";
import AddingCarComponent from "./AddingCarComponent";
import NewSubscriber from "./NewSubscriber";
import { setSubscriberInfo, setCar, addDrivers } from "../services/ProposalService";
import AddingDriverComponent from "./AddingDriverComponent";
import AddPaymentComponent from "./AddPaymentComponent";
import { pay } from "../services/PaymentService";
import AddingInsurancePlan from "./AddingInsurancePlan";
import ReviewPolicyComponent from "./ReviewPolicyComponent";


import { setFranchiseToItemBack } from "../services/ProposalService";
import "./styles.css";

const steps = [
  "Select Subscriber",
  "Adding Car",
  "Adding Driver",
  "Choosing Plan",
  "Payment",
];

function AddProposalComponent() {

  const [proposal, setProposal] = useState([]);

  const [showPayment, setShowPayment] = useState(true);
  const [showSuccesful, setShowSuccesful] = useState(false);

  useEffect(() => {
    getEmptyProposal().then((response) => {
      setProposal(response.data);
    });
  }, []);

  const setSubscriberToProposal = (subscriber) => {
    addSubscriberToProposal(subscriber, proposal.id);
  };

  function sendSubscriberInfo(subscriber) {
    setSubscriberInfo(subscriber, proposal.id);
  };

  function sendCarInfo(licenceNum, car) {
    setCar(proposal.id, licenceNum, car).then(
      (response) => {
        alert("Successful adding");
      }, (error) => {
        alert("Operation failed");
      }
    );
  }

  async function sendDriver(drivers) {
    console.log("uzoma id:" + proposal.id)
    console.log("uzoma drivere:" + drivers)
    await addDrivers(proposal.id, drivers);
  }

  async function savePay(idPaymentMode, bankpayment, cardpayment, chequepayment) {
    console.log(idPaymentMode)
    let prop = {
      bankPayment: bankpayment,
      cardPayment: cardpayment,
      chequePayment: chequepayment,
      paymentModeId: idPaymentMode,
      proposalId: proposal.id
    }

    console.log(prop)
    await pay(prop).then(
      (response) => {
        setShowPayment(false);
        setShowSuccesful(true);
      }, (error) => {
        alert("Operation failed");
      }
    );
  }

  async function setFranchiseToItem(percentage, itemId, selectedPlanId) {
    console.log("addproposalcomp: p: " + percentage + " itemid " + itemId + " planid " + selectedPlanId + " proposalid " + proposal.id)
    await setFranchiseToItemBack(percentage, selectedPlanId, itemId, proposal.id).then(
      (response) => {
        setProposal(response.data)
      })
  }

  const [activeStep, setActiveStep] = React.useState(0);
  const [skipped, setSkipped] = React.useState(new Set());

  const isStepSkipped = (step) => {
    return skipped.has(step);
  };

  const handleNext = async () => {
    let newSkipped = skipped;
    if (isStepSkipped(activeStep)) {
      newSkipped = new Set(newSkipped.values());
      newSkipped.delete(activeStep);
    }
    // pozivanje funkcije - testiranje
    setActiveStep((prevActiveStep) => prevActiveStep + 1);
    setSkipped(newSkipped);
    console.log(activeStep)

  };

  const handleBack = () => {
    setActiveStep((prevActiveStep) => prevActiveStep - 1);
  };

  const handleReset = () => {
    setActiveStep(0);
  };

  // hookovi koji pamte klikove za otvaranje komponenti
  const [showAddSub, setAddSub] = useState(false);
  const [showNewSub, setShowNewSub] = useState(false);
  const [showTrigger, setShowTrigger] = useState(false);

  function handleShowingComponent(flag) {
    if (flag === 1) {
      setShowTrigger(true);
      setAddSub(true);
      setShowNewSub(false);
    } else if (flag === 0) {
      setShowTrigger(true);
      setShowNewSub(true);
      setAddSub(false);
    }
  }

  function BoxContain() {
    return (
      <div>
        {showAddSub && (
          <div>
            <AddingSubscriber
              setSubscriberToProposal={setSubscriberToProposal}
            /></div>)}
        {showNewSub && (
          <div>
            <NewSubscriber sendSubscriberInfo={sendSubscriberInfo} />
          </div>)}
      </div>
    )
  }

  // za senku iza dugmeta
  const [choosedButton, setChoosedButton] = useState(null);

  function conditionalRenderPage() {
    if (activeStep === 0) {
      return (
        <React.Fragment>
          <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
            <div align="center">
              <button onClick={() => { handleShowingComponent(1); setChoosedButton(1);; }}
                className={`clickableImage ${choosedButton === 1 ? 'active' : ''}`}>
                <img src={require('../resources/subscriberlist.png')} width="200px" /></button>
              <button onClick={() => { handleShowingComponent(0); setChoosedButton(0);; }}
                className={`clickableImage ${choosedButton === 0 ? 'active' : ''}`}>
                <img src={require('../resources/subscribernew.png')} width="200px" /></button>
            </div>
            {showTrigger && <BoxContain />}
          </Typography>
        </React.Fragment >)
    } else if (activeStep === 1) {
      return (
        <React.Fragment>
          <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
            <AddingCarComponent sendCarInfo={sendCarInfo} />
          </Typography>
        </React.Fragment>)
    } else if (activeStep === 2) {
      return (
        <React.Fragment>
          <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
            <AddingDriverComponent sendDriver={sendDriver}
            />
          </Typography>
        </React.Fragment>)
    } else if (activeStep === 3) {
      return (
        <React.Fragment>
          <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
            <AddingInsurancePlan setFranchiseToItem={setFranchiseToItem}
            />
          </Typography>
        </React.Fragment>)
    }
    // else if (activeStep === 4) {
    //   return (
    //     <React.Fragment>
    //       <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
    //         <ReviewPolicyComponent proposal={proposal} />
    //       </Typography>
    //     </React.Fragment>)
    // }
    else if (activeStep === 4) {
      return (
        <React.Fragment>
          <Typography component={"span"} sx={{ mt: 2, mb: 1 }}>
            {showPayment && (<AddPaymentComponent savePay={savePay} />)}
            {showSuccesful && (<div className="images"><img src={require('../resources/sucessful.png')} width="350px" /></div>)}
          </Typography>

        </React.Fragment >)
    }
  }



  return (
    <Box mt={4} ml={10} sx={{ width: "90%" }}>
      <Stepper activeStep={activeStep}>
        {steps.map((label, index) => {
          const stepProps = {};
          const labelProps = {};
          if (isStepSkipped(index)) {
            stepProps.completed = false;
          }
          return (
            <Step key={label} {...stepProps}>
              <StepLabel {...labelProps}>{label}</StepLabel>
            </Step>
          );
        })}
      </Stepper>
      {activeStep === steps.length ? (
        <React.Fragment>
          <Typography sx={{ mt: 2, mb: 1 }}>
            All steps completed - you&apos;re finished
          </Typography>
          <Box sx={{ display: "flex", flexDirection: "row", pt: 2 }}>
            <Box sx={{ flex: "1 1 auto" }} />
            <Button onClick={handleReset}>Reset</Button>
          </Box>
        </React.Fragment>
      ) : (
        <div>
          {conditionalRenderPage()}
        </div>
      )}
      <Box sx={{ display: "flex", flexDirection: "row", pt: 2 }}>
        <Button
          color="inherit"
          disabled={activeStep === 0}
          onClick={handleBack}
          sx={{ mr: 1 }}
        >
          Back
        </Button>
        <Box sx={{ flex: "1 1 auto" }} />

        <Button onClick={handleNext}>
          {activeStep === steps.length - 1 ? "Finish" : "Next"}
        </Button>
      </Box>
    </Box>
  );
}

export default AddProposalComponent;
