package streams;

import java.io.*;

public class BinaryStreams {
    static void main() {
//        IO.println(File.separatorChar);
//        new File("");
        writeIntToBinary(6767);
        readBinaryToInt();
    }

    static void writeIntToBinary(int num) {
        try {
            DataOutputStream stream = new DataOutputStream(
                    new BufferedOutputStream(
                            new FileOutputStream("flower")
                    )
            );
            stream.writeInt(num);
            stream.close();
        } catch (RuntimeException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void readBinaryToInt() {
        try {
            DataInputStream stream = new DataInputStream(
                    new BufferedInputStream(
                            new FileInputStream("flower")
                    )
            );
            System.out.println(stream.readInt());
        } catch (RuntimeException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
