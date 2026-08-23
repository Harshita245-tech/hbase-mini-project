import java.io.IOException;

import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.mapreduce.TableMapper;
import org.apache.hadoop.hbase.util.Bytes;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class CsvToHBaseMapper
        extends Mapper<LongWritable, Text, Text, Put> {

    @Override
    protected void map(
            LongWritable key,
            Text value,
            Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        String[] fields = line.split(",");

        if (fields.length != 4) {
            return;
        }

        String id = fields[0];
        String name = fields[1];
        String department = fields[2];
        String salary = fields[3];

        Put put = new Put(Bytes.toBytes(id));

        put.addColumn(
                Bytes.toBytes("personal"),
                Bytes.toBytes("name"),
                Bytes.toBytes(name));

        put.addColumn(
                Bytes.toBytes("work"),
                Bytes.toBytes("department"),
                Bytes.toBytes(department));

        put.addColumn(
                Bytes.toBytes("work"),
                Bytes.toBytes("salary"),
                Bytes.toBytes(salary));

        context.write(new Text(id), put);
    }
}
