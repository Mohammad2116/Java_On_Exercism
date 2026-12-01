CREATE TABLE IF NOT EXISTS twofer(input TEXT, response TEXT);

UPDATE twofer
SET response = 
    'One for ' ||
    IIF(input=='', 'you', input) || 
    ', one for me.';