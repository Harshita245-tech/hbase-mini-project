import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.mapreduce.TableOutputFormat;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;

public class CsvToHBaseDriver {

    public static void main(String[] args) throws Exception {

        Configuration config = HBaseConfiguration.create();

        // HBase / ZooKeeper
        config.set("hbase.zookeeper.quorum", "localhost");
        config.set("hbase.zookeeper.property.clientPort", "2181");

        // HDFS
        config.set("fs.defaultFS", "hdfs://localhost:9000");

        // HBase output table
        config.set(
            TableOutputFormat.OUTPUT_TABLE,
            "employees"
        );

        Job job = Job.getInstance(config, "CSV to HBase");

        job.setJarByClass(CsvToHBaseDriver.class);

        // Mapper
        job.setMapperClass(CsvToHBaseMapper.class);

        // Mapper output
        job.setMapOutputKeyClass(
            org.apache.hadoop.io.Text.class
        );

        job.setMapOutputValueClass(Put.class);

        // HBase output
        job.setOutputFormatClass(TableOutputFormat.class);

        // HDFS input
        FileInputFormat.addInputPath(
            job,
            new Path(
                "hdfs://localhost:9000/user/harshita/input/employees.csv"
            )
        );

        // No reducer needed
        job.setNumReduceTasks(0);

        System.exit(
            job.waitForCompletion(true) ? 0 : 1
        );
    }
}
