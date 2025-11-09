
select * from QUESTION

SELECT id FROM (
		        SELECT q.id FROM question q
		        WHERE q.language = :language
		        ORDER BY DBMS_RANDOM.VALUE
		    )
		    WHERE ROWNUM <= :numQ