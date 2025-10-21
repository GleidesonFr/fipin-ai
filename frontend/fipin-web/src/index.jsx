import React from "react";
import ReactDOM from "react-dom/client";
import { ThemeProvider, CssBaseLine } from "@emotion/material";
import theme from "./theme";
import App from "./App";


ReactDOM.createRoot(document.getElementById("root")).render(
    <ThemeProvider theme={theme}>
        <App />
    </ThemeProvider>
);