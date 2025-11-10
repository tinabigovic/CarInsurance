import axios from "axios";

const PROPOSAL_API_BASE_URL = "http://localhost:8080/api/proposals/";

export function getProposals() {
  return axios.get(PROPOSAL_API_BASE_URL);
}

export function getEmptyProposal() {
  let r = axios.post(PROPOSAL_API_BASE_URL);
  console.log(r);
  return r;
}

// dodavanje vec postojeceg subscribera na proposal
export function addSubscriberToProposal(subscriberId, proposalId) {
  console.log(
    "ProposalService: subscriberId: " + subscriberId + ", proposalId: " + proposalId
  );
  axios.put(PROPOSAL_API_BASE_URL + "?idProposal=" + proposalId + "&idSubscriber=" + subscriberId)
}

export function setCar(proposalId, licenceNum, carId) {
  return axios.put(PROPOSAL_API_BASE_URL + "car/?proposalId=" + proposalId + "&licenceNum=" + licenceNum + "&carId=" + carId);
}

export function addDrivers(proposalId, selectDrivers) {
  return axios.put(PROPOSAL_API_BASE_URL + "drivers/?proposalId=" + proposalId, selectDrivers);
}
  // dodavanje novog subscribera na proposal
  export function setSubscriberInfo(subscriber, proposalId) {
    return axios.put(PROPOSAL_API_BASE_URL + "subscriber?idProposal=" + proposalId, subscriber)
  }


  export function setFranchiseToItemBack(percentage, selectedPlanId, itemId, proposalId) {
    return axios.put(
      PROPOSAL_API_BASE_URL +
      "franchise?percentage=" + percentage +
      "&planId=" + selectedPlanId +
      "&itemId=" + itemId +
      "&proposalId=" + proposalId);
  }

  export function getProposal(id) {
    return axios.get(PROPOSAL_API_BASE_URL + id);

  }