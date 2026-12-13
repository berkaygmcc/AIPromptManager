import { app, BrowserWindow, Menu } from "electron";
import path from "node:path"; // Dosya yollarıyla çalışmayı sağlayan Node.js modülünü aktarıyor


const __dirname = import.meta.dirname;

function createWindow() {
    const mainWindow = new BrowserWindow({
        width: 1200,
        height: 800,
        minWidth: 1000,
        minHeight: 650,
        webPreferences: {
            preload: path.join(__dirname, "preload.js"),
            contextIsolation: true,
            nodeIntegration: false
        },
        title: "AI Prompt Manager"
    });

    mainWindow.loadURL("http://localhost:5173");
    mainWindow.webContents.openDevTools();
}
app.setName("AI Prompt Manager");

app.whenReady().then(() => {
    Menu.setApplicationMenu(null)
    createWindow();
});

app.on("window-all-closed", () =>{
    if(process.platform != "darwin"){
        app.quit();
    }
})