import { createTheme } from "@mui/material";

const theme = createTheme({
    palette: {
        primary: {
            main: "#00bfff"
        },
        secondary: {
            main: "#0099cc"
        },
        background: {
            default: "#ffffff"
        },
        text: {
            primary: "#222222",
            secondary: "#555555"
        }
    },
    typography: {
        fontFamily: "Poppins, Roboto, Arial, sans-serif",
    },
});

export default theme;