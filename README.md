# HBase-Hadoop Mini Project

## Overview

This mini project demonstrates an end-to-end Hadoop and HBase integration pipeline.

The project takes employee data from a CSV file, stores the raw data in HDFS, processes it using a Hadoop MapReduce job, and writes the records into an HBase table.

## Project Flow

CSV File
   ↓
HDFS
   ↓
MapReduce Mapper
   ↓
HBase employees Table
   ↓
Verification

## Technologies Used

- Apache Hadoop
- HDFS
- YARN
- Apache HBase
- Apache ZooKeeper
- Java
- MapReduce

## Input Dataset

The project uses `employees.csv` containing:

| Employee ID | Name | Department | Salary |
|---|---|---|---:|
| 101 | John | Engineering | 75000 |
| 102 | Priya | Marketing | 65000 |
| 103 | Wei | Engineering | 80000 |
| 104 | Ana | Sales | 60000 |
| 105 | Omar | Marketing | 67000 |

## HDFS Storage

The CSV file is uploaded to:

`/user/harshita/input/employees.csv`

## HBase Table

Table name:

`employees`

Column families:

- `personal`
- `work`

The employee name is stored under `personal:name`.

Department and salary are stored under:

- `work:dept`
- `work:salary`

## MapReduce

`CsvToHBaseMapper.java` reads each CSV record and converts it into an HBase `Put` operation.

`CsvToHBaseDriver.java` configures and runs the map-only MapReduce job using HBase `TableOutputFormat`.

## Verification

The project includes `VerifyEmployees.java` to scan the HBase table and verify the stored employee records.

Final verified output:

```text
101 | John | Engineering | 75000
102 | Priya | Marketing | 65000
103 | Wei | Engineering | 80000
104 | Ana | Sales | 60000
105 | Omar | Marketing | 67000
