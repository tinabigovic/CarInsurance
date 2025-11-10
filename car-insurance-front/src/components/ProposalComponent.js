import React, { useState, useEffect } from "react";
import { useNavigate, Link } from "react-router-dom";
import { getProposals } from "../services/ProposalService";

function ProposalComponent() {
  const [proposals, setProposals] = useState([]);

  useEffect(() => {
    getProposals().then((response) => {
      setProposals(response.data);
    });
  }, []);

  function isCompleted(props) {
    if (props.proposalStatus === "CONFIRMED") {
      return true;
    } else {
      return false;
    }
  }

  function writeBool(props) {
    if (props.isValid) {
      return String(props.isValid);
    } else {
      return String(props.isValid);
    }
  }

  return (
    <div className="container">
      <br />
      <h3 className="text-center"> Proposal List</h3>

      <br />
      <a
        href="/addProposal"
        className="btn btn-primary btn-md active "
        role="button"
        aria-pressed="true"
      >
        <svg
          xmlns="http://www.w3.org/2000/svg"
          width="16"
          height="16"
          fill="currentColor"
          className="bi bi-plus-circle"
          viewBox="0 0 16 16"
        >
          <path d="M8 15A7 7 0 1 1 8 1a7 7 0 0 1 0 14zm0 1A8 8 0 1 0 8 0a8 8 0 0 0 0 16z" />
          <path d="M8 4a.5.5 0 0 1 .5.5v3h3a.5.5 0 0 1 0 1h-3v3a.5.5 0 0 1-1 0v-3h-3a.5.5 0 0 1 0-1h3v-3A.5.5 0 0 1 8 4z" />
        </svg>{" "}
        Add proposal
      </a>
      <br />
      <br />
      <table className="table border shadow">
        <thead>
          <tr>
            <th scope="col">Id</th>
            <th scope="col">Is Valid</th>
            <th scope="col">Creation Date</th>
            <th scope="col">Amount</th>
            <th scope="col">Licence Number</th>
          </tr>
        </thead>
        <tbody>
          {proposals.map((proposal) => (
            <tr key={proposal.id}>
              <td> {proposal.id}</td>
              <td> {proposal.isValid}</td>
              <td> {proposal.creationDate}</td>
              <td> {proposal.amount}</td>
              <td> {proposal.licenceNum}</td>
              <td>
                {isCompleted(proposal) ? (
                  <Link className="btn btn-primary mx-2">PDF</Link>
                ) : (
                  <Link
                    className="btn btn-danger mx-2"
                    to={`/addInfo/${proposal.id}`}
                  >
                    Edit
                  </Link>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default ProposalComponent;
