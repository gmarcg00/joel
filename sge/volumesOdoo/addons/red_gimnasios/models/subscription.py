# -*- coding: utf-8 -*-

from odoo import models, fields, api


class subscription(models.Model):
    _name = 'red_gimnasios.subscription'
    _description = 'red_gimnasios.subscription'
    _sql_constaints = [
        ('unique_name','unique(email)','El email debe ser unico')
    ]

    name = fields.Char()
    request_date = fields.Date(default=fields.Date.today)
    email = fields.Char()
    status = fields.Selection(selection=[('borrador','Borrador'),('aprobada','Aprobada'),('rechazada','Rechazada')])