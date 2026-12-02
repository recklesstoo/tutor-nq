// Instalador de escritorio: abre la app web publicada. Así cada vez que abres el programa ves la versión nueva
// y los datos de Yahoo actualizados, sin reinstalar.
const { app, BrowserWindow, shell, Menu } = require('electron');

const APP_URL = 'https://recklesstoo.github.io/tutor-nq/';
const ORIGIN = new URL(APP_URL).origin;

function createWindow() {
  Menu.setApplicationMenu(null);
  const win = new BrowserWindow({
    width: 1440, height: 920, minWidth: 980, minHeight: 640,
    title: 'Tutor de Entradas y Salidas',
    backgroundColor: '#0E181C',
    autoHideMenuBar: true,
    webPreferences: { contextIsolation: true, sandbox: true, spellcheck: false }
  });
  win.loadURL(APP_URL);
  // Enlaces a otros sitios (por ejemplo, la página de claves de OpenRouter) se abren en el navegador.
  win.webContents.setWindowOpenHandler(({ url }) => { shell.openExternal(url); return { action: 'deny' }; });
  win.webContents.on('will-navigate', (e, url) => {
    if (new URL(url).origin !== ORIGIN) { e.preventDefault(); shell.openExternal(url); }
  });
}

if (!app.requestSingleInstanceLock()) {
  app.quit();
} else {
  app.on('second-instance', () => {
    const w = BrowserWindow.getAllWindows()[0];
    if (w) { if (w.isMinimized()) w.restore(); w.focus(); }
  });
  app.whenReady().then(createWindow);
  app.on('window-all-closed', () => app.quit());
}
