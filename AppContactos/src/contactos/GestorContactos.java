package contactos;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class GestorContactos {

    private static final String FILE_NAME = "friendsContact.txt";
    private static final String TEMP_FILE_NAME = "temp.txt";
    private final File file;

    public GestorContactos() {
        this.file = new File(FILE_NAME);
    }

    public String create(String newName, long newNumber) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            RandomAccessFile raf = new RandomAccessFile(file, "rw");
            boolean found = false;
            String nameNumberString;
            String name;
            long number;

            while (raf.getFilePointer() < raf.length()) {
                nameNumberString = raf.readLine();
                String[] lineSplit = nameNumberString.split("!");
                name = lineSplit[0];
                number = Long.parseLong(lineSplit[1]);

                if (name.equals(newName) || number == newNumber) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                nameNumberString = newName + "!" + String.valueOf(newNumber);
                raf.writeBytes(nameNumberString);
                raf.writeBytes(System.lineSeparator());
                raf.close();
                return "Contacto agregado";
            } else {
                raf.close();
                return "Nombre o número ya existente";
            }
        } catch (IOException ioe) {
            return ioe.toString();
        } catch (NumberFormatException nef) {
            return nef.toString();
        }
    }

    public String read() {
        StringBuilder salida = new StringBuilder();
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            RandomAccessFile raf = new RandomAccessFile(file, "rw");
            String nameNumberString;
            String name;
            long number;

            while (raf.getFilePointer() < raf.length()) {
                nameNumberString = raf.readLine();
                String[] lineSplit = nameNumberString.split("!");
                name = lineSplit[0];
                number = Long.parseLong(lineSplit[1]);

                salida.append("Nombre contacto: ").append(name).append("\n")
                      .append("Número contacto: ").append(number).append("\n\n");
            }

            raf.close();
            return salida.toString();
        } catch (IOException ioe) {
            return ioe.toString();
        } catch (NumberFormatException nef) {
            return nef.toString();
        }
    }

    public String update(String inputName, long newNumber) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            RandomAccessFile raf = new RandomAccessFile(file, "rw");
            boolean found = false;
            String nameNumberString;
            String name;
            long number;
            int index;

            while (raf.getFilePointer() < raf.length()) {
                nameNumberString = raf.readLine();
                String[] lineSplit = nameNumberString.split("!");
                name = lineSplit[0];
                number = Long.parseLong(lineSplit[1]);

                if (name.equals(inputName)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                File tmpFile = new File(TEMP_FILE_NAME);
                RandomAccessFile tmpraf = new RandomAccessFile(tmpFile, "rw");
                raf.seek(0);

                while (raf.getFilePointer() < raf.length()) {
                    nameNumberString = raf.readLine();
                    index = nameNumberString.indexOf('!');
                    name = nameNumberString.substring(0, index);

                    if (name.equals(inputName)) {
                        nameNumberString = name + "!" + String.valueOf(newNumber);
                    }

                    tmpraf.writeBytes(nameNumberString);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);

                while (tmpraf.getFilePointer() < tmpraf.length()) {
                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }

                raf.setLength(tmpraf.length());
                tmpraf.close();
                raf.close();
                tmpFile.delete();
                return "Contacto actualizado";
            } else {
                raf.close();
                return "El nombre de contacto no existe";
            }
        } catch (IOException ioe) {
            return ioe.toString();
        } catch (NumberFormatException nef) {
            return nef.toString();
        }
    }

    public String delete(String inputName) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            RandomAccessFile raf = new RandomAccessFile(file, "rw");
            boolean found = false;
            String nameNumberString;
            String name;
            long number;
            int index;

            while (raf.getFilePointer() < raf.length()) {
                nameNumberString = raf.readLine();
                String[] lineSplit = nameNumberString.split("!");
                name = lineSplit[0];
                number = Long.parseLong(lineSplit[1]);

                if (name.equals(inputName)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                File tmpFile = new File(TEMP_FILE_NAME);
                RandomAccessFile tmpraf = new RandomAccessFile(tmpFile, "rw");
                raf.seek(0);

                while (raf.getFilePointer() < raf.length()) {
                    nameNumberString = raf.readLine();
                    index = nameNumberString.indexOf('!');
                    name = nameNumberString.substring(0, index);

                    if (name.equals(inputName)) {
                        continue;
                    }

                    tmpraf.writeBytes(nameNumberString);
                    tmpraf.writeBytes(System.lineSeparator());
                }

                raf.seek(0);
                tmpraf.seek(0);

                while (tmpraf.getFilePointer() < tmpraf.length()) {
                    raf.writeBytes(tmpraf.readLine());
                    raf.writeBytes(System.lineSeparator());
                }

                raf.setLength(tmpraf.length());
                tmpraf.close();
                raf.close();
                tmpFile.delete();
                return "Contacto eliminado";
            } else {
                raf.close();
                return "El nombre de contacto no existe";
            }
        } catch (IOException ioe) {
            return ioe.toString();
        } catch (NumberFormatException nef) {
            return nef.toString();
        }
    }
}