# Write your MySQL query statement below
#select distinct user_id ,count(follower_id) as followers_count 
#from followers group by user_id,follower_id;


select user_id,count(user_id) as followers_count
from followers
group by user_id
order by user_id