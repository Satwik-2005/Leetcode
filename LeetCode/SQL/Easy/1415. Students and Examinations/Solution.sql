# Write your MySQL query statement below
SELECT
    stu.student_id,
    stu.student_name,
    su.subject_name,
    COUNT(e.subject_name) as attended_exams
FROM Students stu
CROSS JOIN Subjects su
LEFT JOIN Examinations e
ON (
    stu.student_id = e.student_id 
    AND
    su.subject_name = e.subject_name
)
GROUP BY stu.student_id , stu.student_name , su.subject_name
ORDER BY stu.student_id , su.subject_name;