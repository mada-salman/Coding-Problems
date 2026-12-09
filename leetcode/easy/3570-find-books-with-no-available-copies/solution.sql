# Write your MySQL query statement below

select l.book_id,l.title,l.author,l.genre,l.publication_year,l.total_copies as current_borrowers
from library_books l join borrowing_records b
on l.book_id=b.book_id
where b.return_date is null
group by book_id
having l.total_copies=count(b.book_id)
order by l.total_copies desc,l.title asc; 