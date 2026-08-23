import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.client.Table;
import org.apache.hadoop.hbase.util.Bytes;

public class VerifyEmployees {

    public static void main(String[] args) throws Exception {

        Configuration config = HBaseConfiguration.create();

        config.set("hbase.zookeeper.quorum", "localhost");
        config.set("hbase.zookeeper.property.clientPort", "2181");

        Connection connection = ConnectionFactory.createConnection(config);
        Table table = connection.getTable(
                TableName.valueOf("employees")
        );

        Scan scan = new Scan();

        ResultScanner scanner = table.getScanner(scan);

        for (Result result : scanner) {

            String id = Bytes.toString(result.getRow());

            String name = Bytes.toString(
                    result.getValue(
                            Bytes.toBytes("personal"),
                            Bytes.toBytes("name")
                    )
            );

            String department = Bytes.toString(
                    result.getValue(
                            Bytes.toBytes("work"),
                            Bytes.toBytes("department")
                    )
            );

            String salary = Bytes.toString(
                    result.getValue(
                            Bytes.toBytes("work"),
                            Bytes.toBytes("salary")
                    )
            );

            System.out.println(
                    id + " | " + name + " | "
                    + department + " | " + salary
            );
        }

        scanner.close();
        table.close();
        connection.close();
    }
}
