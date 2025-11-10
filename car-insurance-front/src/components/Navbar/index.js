import Container from 'react-bootstrap/Container';
import Nav from 'react-bootstrap/Nav';
import Navbar from 'react-bootstrap/Navbar';
import NavDropdown from 'react-bootstrap/NavDropdown';
import "./../styles.css";


const Navbar2 = () => {
  return (
    <Navbar bg="white" expand="lg">
      <Container>
        <Navbar.Brand href="/login"><img src={require('../../resources/carLOGO.png')} className="logoImg" /></Navbar.Brand>
        <Navbar.Toggle aria-controls="basic-navbar-nav" />
        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            <Nav.Link href="/allProposals" style={{ fontSize: '20px' }}>Proposals</Nav.Link>
            <NavDropdown title="Cars" id="basic-nav-dropdown" style={{ fontSize: '20px' }}>
              <NavDropdown.Item href="/carCrud">Car</NavDropdown.Item>
              <NavDropdown.Item href="/modelCrud">
                Model
              </NavDropdown.Item>
              <NavDropdown.Item href="/brandCrud" >Brand</NavDropdown.Item>
            </NavDropdown>
            <NavDropdown title="Location" id="basic-nav-dropdown" style={{ fontSize: '20px' }}>
              <NavDropdown.Item href="/addressCrud">Address</NavDropdown.Item>
              <NavDropdown.Item href="/cityCrud">
                City
              </NavDropdown.Item>
              <NavDropdown.Item href="/countryCrud">Country</NavDropdown.Item>
            </NavDropdown>
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
};

export default Navbar2;
