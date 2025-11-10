import "../components/styles.css"

const Login = () => {
  return (
    <div
      style={{
        display: "flex",
        justifyContent: "center",
        alignItems: "center",
        height: "100vh",
      }}
    >
      <img src={require('../resources/landing.png')} className='landingImg' />
    </div>
  );
};

export default Login;
