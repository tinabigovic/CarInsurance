import React, { useEffect, useState } from "react";
import { getProposal } from "../services/ProposalService";

function ReviewPolicyComponent(props) {

    const [proposal, setProposal] = useState('');
    // useEffect(() => {
    //     getProposal(props.proposalId).then((response) => {
    //         setProposal(response.data);
    //     });
    // }, []);

    useEffect(() => {
        setProposal(props.proposal);
    });

return (
    <div className="container">
        <div className="row">
            <h3>Proposal info:</h3>
            <div className="sm-col-3">
                <h5>{proposal.id}</h5>
            </div>
            <div className="sm-col-3">
                <h5>{proposal.amount}</h5>
            </div>
            <div className="sm-col-3">
                <h5>{proposal.creationDate}</h5>
            </div>
            <div className="sm-col-3">
                <h5>{proposal.licenceNum}</h5>
            </div>
        </div>
        <div className="row">
            <h3>Policy info:</h3>
            <div className="sm-col-4">
                <h5></h5>
            </div>
        </div>
        <div className="row">
            <h3>Insurance plan info:</h3>
            <div className="sm-col-6">
                {/* <h5>{proposal.insurancePlan.name}</h5> */}
            </div>
            <div className="sm-col-6">
                {/* <h5>{proposal.insurancePlan.isPremium}</h5> */}
            </div>
            {/* napamirati iteme */}
        </div>
        <div className="row">
            <h3>Subscriber info:</h3>
            <div className="sm-col-2">
                <h5>{proposal.car.model.name}</h5>
            </div>
            {/* <div className="sm-col-2">
                <h5>{proposal.subscriber.lastName}</h5>
            </div>
            <div className="sm-col-2">
                <h5>{proposal.subscriber.jmbg}</h5>
            </div>
            <div className="sm-col-2">
                <h5>{proposal.subscriber.birthDate}</h5>
            </div>
            <div className="sm-col-2">
                <h5>{proposal.subscriber.gender}</h5>
            </div>
            <div className="sm-col-2">
                <h5>{proposal.subscriber.contact.mobilePhone}</h5>
            </div> */}
        </div>
    </div>
);
}

export default ReviewPolicyComponent;