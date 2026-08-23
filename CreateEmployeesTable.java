import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.ColumnFamilyDescriptorBuilder;
import org.apache.hadoop.hbase.client.TableDescriptorBuilder;

public class CreateEmployeesTable {

    public static void main(String[] args) throws Exception {

        Configuration config = HBaseConfiguration.create();
        config.set("hbase.zookeeper.quorum", "localhost");
        config.set("hbase.zookeeper.property.clientPort", "2181");

        Connection connection = ConnectionFactory.createConnection(config);
        Admin admin = connection.getAdmin();

        TableName tableName = TableName.valueOf("employees");

        if (!admin.tableExists(tableName)) {

            TableDescriptorBuilder tableBuilder =
                    TableDescriptorBuilder.newBuilder(tableName);

            tableBuilder.setColumnFamily(
                    ColumnFamilyDescriptorBuilder.newBuilder(
                            "personal".getBytes()).build());

            tableBuilder.setColumnFamily(
                    ColumnFamilyDescriptorBuilder.newBuilder(
                            "work".getBytes()).build());

            admin.createTable(tableBuilder.build());

            System.out.println("Employees table created successfully.");

        } else {
            System.out.println("Employees table already exists.");
        }

        admin.close();
        connection.close();
    }
}
